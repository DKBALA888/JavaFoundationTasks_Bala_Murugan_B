DELIMITER $$

CREATE PROCEDURE sp_low_balance_notifications()
BEGIN
    DECLARE done BOOLEAN DEFAULT FALSE;
    DECLARE v_id INT;

    DECLARE cur CURSOR FOR
        SELECT subscriber_id
        FROM Subscribers
        WHERE subscriber_type = 'PREPAID'
        AND balance < 50;

    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET done = TRUE;

    OPEN cur;

    read_loop: LOOP

        FETCH cur INTO v_id;

        IF done THEN
            LEAVE read_loop;
        END IF;

        INSERT INTO Notifications(
            subscriber_id, message
        )
        VALUES(
            v_id,
            'Low balance. Please recharge.'
        );

    END LOOP;

    CLOSE cur;

END $$

DELIMITER ;



CALL sp_low_balance_notifications();

SELECT * FROM Notifications;