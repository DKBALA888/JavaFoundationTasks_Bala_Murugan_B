DELIMITER $$

CREATE PROCEDURE sp_recharge(
    IN p_id INT,
    IN p_plan INT,
    IN p_amount DECIMAL(10,2),
    OUT p_new_balance DECIMAL(10,2)
)
BEGIN
    DECLARE v_type VARCHAR(20) DEFAULT NULL;
    DECLARE v_price DECIMAL(10,2) DEFAULT NULL;
    DECLARE v_days INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SET p_new_balance = NULL;
        RESIGNAL;
    END;

    SET p_new_balance = NULL;

    START TRANSACTION;

    IF p_amount IS NULL OR p_amount <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid recharge amount';
    END IF;

    SELECT subscriber_type
    INTO v_type
    FROM Subscribers
    WHERE subscriber_id = p_id
    FOR UPDATE;

    IF v_type IS NULL OR v_type <> 'PREPAID' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid prepaid subscriber';
    END IF;

    SELECT recharge_amount, validity_days
    INTO v_price, v_days
    FROM Plans
    WHERE plan_id = p_plan
    AND plan_type = 'PREPAID'
    AND status = 'ACTIVE'
    FOR UPDATE;

    IF v_price IS NULL OR p_amount <> v_price THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid plan or recharge amount';
    END IF;

    UPDATE Subscribers
    SET balance = balance + p_amount,
        plan_id = p_plan,
        validity_date = DATE_ADD(
            GREATEST(
                COALESCE(validity_date, CURDATE()),
                CURDATE()
            ),
            INTERVAL v_days DAY
        )
    WHERE subscriber_id = p_id;

    INSERT INTO RechargeHistory(
        subscriber_id, plan_id, amount
    )
    VALUES(p_id, p_plan, p_amount);

    SELECT balance
    INTO p_new_balance
    FROM Subscribers
    WHERE subscriber_id = p_id;

    COMMIT;

END $$

DELIMITER ;


CALL sp_recharge(101, 1, 100, @new_balance);

SELECT @new_balance AS new_balance;


SELECT * FROM RechargeHistory
WHERE subscriber_id = 101;







DELIMITER $$

CREATE FUNCTION fn_validity_days_left(
    p_id INT
)
RETURNS INT
NOT DETERMINISTIC
READS SQL DATA
BEGIN
    DECLARE v_date DATE;

    SELECT MAX(validity_date)
    INTO v_date
    FROM Subscribers
    WHERE subscriber_id = p_id;

    RETURN GREATEST(
        DATEDIFF(v_date, CURDATE()), 0
    );
END $$

DELIMITER ;





SELECT
    subscriber_id,
    subscriber_name,
    validity_date,
    fn_validity_days_left(subscriber_id)
        AS days_left
FROM vw_prepaid_subscribers;