DELIMITER $$

CREATE PROCEDURE sp_pending_followups()
BEGIN
    DECLARE done BOOLEAN DEFAULT FALSE;
    DECLARE v_order_id INT;

    DECLARE cur CURSOR FOR
        SELECT order_id
        FROM Orders
        WHERE status = 'Pending'
        AND order_date < NOW() - INTERVAL 3 DAY;

    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET done = TRUE;

    OPEN cur;

    read_loop: LOOP

        FETCH cur INTO v_order_id;

        IF done THEN
            LEAVE read_loop;
        END IF;

        INSERT INTO FollowUps(order_id, remarks)
        VALUES(
            v_order_id,
            'Pending for more than three days'
        )
        ON DUPLICATE KEY UPDATE
            order_id = FollowUps.order_id;

    END LOOP;

    CLOSE cur;
END $$

DELIMITER ;



CALL sp_pending_followups();

SELECT * FROM FollowUps;



IF v_stock < p_quantity THEN
    SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Insufficient stock';
END IF;


CALL sp_place_order(1, 101, 999, @order_id);