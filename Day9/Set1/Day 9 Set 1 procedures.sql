DELIMITER $$

CREATE PROCEDURE sp_place_order(
    IN p_customer_id INT,
    IN p_product_id INT,
    IN p_quantity INT,
    OUT p_order_id INT
)
BEGIN
    DECLARE v_stock INT DEFAULT NULL;
    DECLARE v_price DECIMAL(10,2);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SET p_order_id = NULL;
        RESIGNAL;
    END;

    SET p_order_id = NULL;

    START TRANSACTION;

    IF p_quantity IS NULL OR p_quantity <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Quantity must be positive';
    END IF;

    IF NOT EXISTS (
        SELECT 1 FROM Customers
        WHERE customer_id = p_customer_id
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Customer not found';
    END IF;

    SELECT stock, selling_price
    INTO v_stock, v_price
    FROM Products
    WHERE product_id = p_product_id
    FOR UPDATE;

    IF v_stock IS NULL THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Product not found';
    END IF;

    IF v_stock < p_quantity THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Insufficient stock';
    END IF;

    INSERT INTO Orders(customer_id, status)
    VALUES(p_customer_id, 'Pending');

    SET p_order_id = LAST_INSERT_ID();

    INSERT INTO OrderItems(
        order_id, product_id, quantity, unit_price
    )
    VALUES(
        p_order_id, p_product_id, p_quantity, v_price
    );

    UPDATE Products
    SET stock = stock - p_quantity
    WHERE product_id = p_product_id;

    COMMIT;
END $$

DELIMITER ;



CALL sp_place_order(1, 101, 2, @order_id);

SELECT @order_id AS order_number;






DELIMITER $$

CREATE FUNCTION fn_order_total_with_tax(
    p_order_id INT
)
RETURNS DECIMAL(18,2)
NOT DETERMINISTIC
READS SQL DATA
BEGIN
    DECLARE v_total DECIMAL(18,2);

    SELECT COALESCE(SUM(quantity * unit_price), 0)
    INTO v_total
    FROM OrderItems
    WHERE order_id = p_order_id;

    RETURN ROUND(v_total * 1.18, 2);
END $$

DELIMITER ;




SELECT
    order_id,
    fn_order_total_with_tax(order_id) AS total_with_tax
FROM Orders;