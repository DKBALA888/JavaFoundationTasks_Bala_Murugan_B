CREATE DATABASE IF NOT EXISTS RetailDB;
USE RetailDB;


CREATE TABLE Categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE
) ENGINE = InnoDB;

CREATE TABLE Products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category_id INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    FOREIGN KEY (category_id)
        REFERENCES Categories(category_id),
    CHECK (price > 0),
    CHECK (stock >= 0)
) ENGINE = InnoDB;

CREATE TABLE Customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE
) ENGINE = InnoDB;

CREATE TABLE Orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    order_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(12,2) NOT NULL,
    payment_status ENUM('PENDING', 'PAID', 'FAILED')
        NOT NULL DEFAULT 'PENDING',
    FOREIGN KEY (customer_id)
        REFERENCES Customers(customer_id)
) ENGINE = InnoDB;

CREATE TABLE OrderItems (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id)
        REFERENCES Orders(order_id),
    FOREIGN KEY (product_id)
        REFERENCES Products(product_id),
    CHECK (quantity > 0),
    CHECK (unit_price > 0)
) ENGINE = InnoDB;


INSERT INTO Categories VALUES
(1, 'Electronics'),
(2, 'Clothing');

INSERT INTO Products VALUES
(101, 'Laptop', 1, 50000, 20),
(102, 'Mobile', 1, 20000, 50),
(103, 'Headphones', 1, 2000, 10),
(104, 'Keyboard', 1, 1500, 30),
(105, 'T-Shirt', 2, 500, 100),
(106, 'Jeans', 2, 1500, 40),
(107, 'Jacket', 2, 2500, 15),
(108, 'Shirt', 2, 1000, 60);

INSERT INTO Customers VALUES
(1, 'Arun', 'arun@example.com'),
(2, 'Kumar', 'kumar@example.com'),
(3, 'Priya', 'priya@example.com');


DELIMITER //

CREATE PROCEDURE ReserveStock(
    IN p_customer_id INT,
    IN p_product1 INT,
    IN p_quantity1 INT,
    IN p_product2 INT,
    IN p_quantity2 INT,
    IN p_payment_success BOOLEAN
)
BEGIN
    DECLARE v_price1 DECIMAL(10,2);
    DECLARE v_price2 DECIMAL(10,2);
    DECLARE v_order_id INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    IF p_quantity1 IS NULL OR p_quantity1 <= 0
       OR p_quantity2 IS NULL OR p_quantity2 <= 0
       OR p_product1 IS NULL
       OR p_product2 IS NULL
       OR p_product1 = p_product2 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid order details';

    END IF;

    -- Reserve first product
    UPDATE Products
    SET stock = stock - p_quantity1
    WHERE product_id = p_product1
      AND stock >= p_quantity1;

    IF ROW_COUNT() = 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Insufficient stock for product 1';
    END IF;

    -- Reserve second product
    UPDATE Products
    SET stock = stock - p_quantity2
    WHERE product_id = p_product2
      AND stock >= p_quantity2;

    IF ROW_COUNT() = 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Insufficient stock for product 2';
    END IF;

    -- Retrieve product prices
    SELECT price INTO v_price1
    FROM Products
    WHERE product_id = p_product1;

    SELECT price INTO v_price2
    FROM Products
    WHERE product_id = p_product2;

    -- Insert order
    INSERT INTO Orders
    (customer_id, total_amount, payment_status)
    VALUES (
        p_customer_id,
        (v_price1 * p_quantity1) +
        (v_price2 * p_quantity2),
        'PENDING'
    );

    SET v_order_id = LAST_INSERT_ID();

    -- Insert order lines
    INSERT INTO OrderItems
    (order_id, product_id, quantity, unit_price)
    VALUES
    (v_order_id, p_product1, p_quantity1, v_price1),
    (v_order_id, p_product2, p_quantity2, v_price2);

    -- Simulate payment failure
    IF p_payment_success IS NULL
       OR p_payment_success <> TRUE THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Payment failed';

    END IF;

    UPDATE Orders
    SET payment_status = 'PAID'
    WHERE order_id = v_order_id;

    COMMIT;

    SELECT 'Order placed successfully' AS message,
           v_order_id AS order_id;

END //

DELIMITER ;


CALL ReserveStock(1, 101, 2, 102, 3, TRUE);

SELECT * FROM Products;
SELECT * FROM Orders;
SELECT * FROM OrderItems;




-- Before transaction
SELECT product_id, product_name, stock
FROM Products
WHERE product_id IN (101, 103);

-- Deliberate failure
CALL ReserveStock(2, 101, 1, 103, 100, TRUE);

-- After rollback
SELECT product_id, product_name, stock
FROM Products
WHERE product_id IN (101, 103);



CALL ReserveStock(2, 101, 1, 102, 2, FALSE);

SELECT * FROM Products;
SELECT * FROM Orders;
SELECT * FROM OrderItems;