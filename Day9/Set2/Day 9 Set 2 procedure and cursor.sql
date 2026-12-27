CREATE OR REPLACE VIEW vw_policy_due AS
SELECT
    p.policy_id,
    c.customer_id,
    c.customer_name,
    c.email,
    c.phone,
    p.policy_type,
    p.premium,
    p.expiry_date,
    DATEDIFF(p.expiry_date, CURDATE()) AS days_remaining,
    p.status
FROM Policies p
JOIN Customers c
    ON p.customer_id = c.customer_id
WHERE p.status = 'ACTIVE'
AND p.expiry_date BETWEEN CURDATE()
    AND CURDATE() + INTERVAL 30 DAY;
    
SELECT * FROM vw_policy_due;






DELIMITER $$

CREATE PROCEDURE sp_renew_policy(
    IN p_policy_id INT
)
BEGIN
    DECLARE v_status VARCHAR(20) DEFAULT NULL;
    DECLARE v_old_premium DECIMAL(12,2);
    DECLARE v_new_premium DECIMAL(12,2);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    SELECT status, premium
    INTO v_status, v_old_premium
    FROM Policies
    WHERE policy_id = p_policy_id
    FOR UPDATE;

    IF v_status IS NULL OR v_status <> 'ACTIVE' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Policy must be active';
    END IF;

    IF EXISTS (
        SELECT 1 FROM Claims
        WHERE policy_id = p_policy_id
        AND claim_status = 'PENDING'
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Policy has a pending claim';
    END IF;

    SET v_new_premium =
        fn_premium_with_no_claim_discount(p_policy_id);

    UPDATE Policies
    SET premium = v_new_premium,
        expiry_date = DATE_ADD(expiry_date, INTERVAL 1 YEAR)
    WHERE policy_id = p_policy_id;

    INSERT INTO PolicyAudit(
        policy_id,
        action_type,
        old_status,
        new_status,
        old_premium,
        new_premium
    )
    VALUES(
        p_policy_id,
        'RENEWAL',
        v_status,
        'ACTIVE',
        v_old_premium,
        v_new_premium
    );

    COMMIT;
END $$

DELIMITER ;
USE InsuranceDB;

DROP FUNCTION IF EXISTS fn_premium_with_no_claim_discount;

DELIMITER $$

CREATE FUNCTION fn_premium_with_no_claim_discount(
    p_premium DECIMAL(10,2),
    p_claim_count INT
)
RETURNS DECIMAL(10,2)
DETERMINISTIC
NO SQL
BEGIN
    DECLARE v_premium DECIMAL(10,2);

    IF p_claim_count = 0 THEN
        SET v_premium = p_premium * 0.90;
    ELSE
        SET v_premium = p_premium;
    END IF;

    RETURN v_premium;
END $$

DELIMITER ;
CALL sp_renew_policy(101);

SELECT * FROM Policies
WHERE policy_id = 101;


CALL sp_renew_policy(102);



USE InsuranceDB;

DROP FUNCTION IF EXISTS fn_premium_with_no_claim_discount;

DELIMITER $$

CREATE FUNCTION fn_premium_with_no_claim_discount(
    p_policy_id INT
)
RETURNS DECIMAL(12,2)
NOT DETERMINISTIC
READS SQL DATA
BEGIN
    DECLARE v_base DECIMAL(12,2);

    SELECT MAX(base_premium)
    INTO v_base
    FROM Policies
    WHERE policy_id = p_policy_id;

    IF NOT EXISTS (
        SELECT 1
        FROM Claims
        WHERE policy_id = p_policy_id
        AND claim_status IN (
            'APPROVED', 'PAID', 'PENDING'
        )
    ) THEN
        RETURN ROUND(v_base * 0.90, 2);
    END IF;

    RETURN v_base;
END $$

DELIMITER ;



SELECT
    policy_id,
    policy_type,
    base_premium,
    fn_premium_with_no_claim_discount(policy_id)
        AS calculated_premium
FROM Policies;



DELIMITER $$

CREATE PROCEDURE sp_mark_lapsed(
    INOUT p_count INT
)
BEGIN
    DECLARE done BOOLEAN DEFAULT FALSE;
    DECLARE v_id INT;
    DECLARE v_premium DECIMAL(12,2);
    DECLARE v_count INT DEFAULT 0;

    DECLARE cur CURSOR FOR
        SELECT policy_id, premium
        FROM Policies
        WHERE status = 'ACTIVE'
        AND payment_status = 'UNPAID'
        AND expiry_date < CURDATE()
        FOR UPDATE;

    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET done = TRUE;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    OPEN cur;

    read_loop: LOOP

        FETCH cur INTO v_id, v_premium;

        IF done THEN
            LEAVE read_loop;
        END IF;

        UPDATE Policies
        SET status = 'LAPSED'
        WHERE policy_id = v_id;

        INSERT INTO PolicyAudit(
            policy_id,
            action_type,
            old_status,
            new_status,
            old_premium,
            new_premium
        )
        VALUES(
            v_id,
            'LAPSE',
            'ACTIVE',
            'LAPSED',
            v_premium,
            v_premium
        );

        SET v_count = v_count + 1;

    END LOOP;

    CLOSE cur;

    COMMIT;

    SET p_count = COALESCE(p_count, 0) + v_count;

END $$

DELIMITER ;


SET @processed = 0;

CALL sp_mark_lapsed(@processed);

SELECT @processed AS processed_policies;





SELECT policy_id, payment_status, status
FROM Policies;



SELECT policy_id, action_type,
       old_status, new_status
FROM PolicyAudit
WHERE action_type = 'LAPSE';



SET @processed = 10;

CALL sp_mark_lapsed(@processed);

SELECT @processed AS total_processed;