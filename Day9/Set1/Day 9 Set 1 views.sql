CREATE OR REPLACE VIEW vw_order_summary AS
SELECT
    o.order_id,
    c.customer_name,
    o.order_date,
    p.product_name,
    oi.quantity,
    oi.unit_price,
    oi.quantity * oi.unit_price AS total_amount,
    o.status
FROM Orders o
JOIN Customers c
    ON o.customer_id = c.customer_id
JOIN OrderItems oi
    ON o.order_id = oi.order_id
JOIN Products p
    ON oi.product_id = p.product_id;
    
    
SELECT * FROM vw_order_summary;




CREATE OR REPLACE VIEW vw_low_stock AS
SELECT
    product_id,
    product_name,
    selling_price,
    stock
FROM Products
WHERE stock < 10
WITH CHECK OPTION;

SELECT * FROM vw_low_stock;




UPDATE vw_low_stock
SET stock = 7
WHERE product_id = 102;



UPDATE vw_low_stock
SET stock = 25
WHERE product_id = 102;