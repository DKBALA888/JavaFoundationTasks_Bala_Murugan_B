USE RetailDB;

SELECT
    p.product_id,
    p.product_name,
    c.category_name,
    p.stock
FROM Products p

JOIN Categories c
ON p.category_id = c.category_id

WHERE p.stock < (
    SELECT AVG(p2.stock)
    FROM Products p2
    WHERE p2.category_id = p.category_id
)

ORDER BY p.category_id, p.stock;



INSERT INTO Orders
(order_id, customer_id, order_date,
 total_amount, payment_status)
VALUES
(1001, 1, '2026-01-15', 376500, 'PAID'),
(1002, 2, '2026-02-15', 478000, 'PAID'),
(1003, 3, '2026-03-15', 582500, 'PAID');


INSERT INTO OrderItems
(order_id, product_id, quantity, unit_price)
VALUES
-- January sales
(1001, 101, 5, 50000),
(1001, 102, 4, 20000),
(1001, 103, 8, 2000),
(1001, 104, 6, 1500),
(1001, 105, 10, 500),
(1001, 106, 5, 1500),
(1001, 107, 2, 2500),
(1001, 108, 4, 1000),

-- February sales
(1002, 101, 6, 50000),
(1002, 102, 6, 20000),
(1002, 103, 10, 2000),
(1002, 104, 8, 1500),
(1002, 105, 12, 500),
(1002, 106, 7, 1500),
(1002, 107, 3, 2500),
(1002, 108, 2, 1000),

-- March sales
(1003, 101, 8, 50000),
(1003, 102, 5, 20000),
(1003, 103, 15, 2000),
(1003, 104, 10, 1500),
(1003, 105, 16, 500),
(1003, 106, 8, 1500),
(1003, 107, 5, 2500),
(1003, 108, 5, 1000);



WITH ProductSales AS (
    SELECT
        p.product_id,
        p.product_name,
        c.category_id,
        c.category_name,
        SUM(oi.quantity) AS total_quantity,
        SUM(oi.quantity * oi.unit_price)
            AS total_sales

    FROM Products p

    JOIN Categories c
    ON p.category_id = c.category_id

    JOIN OrderItems oi
    ON p.product_id = oi.product_id

    JOIN Orders o
    ON oi.order_id = o.order_id

    WHERE o.payment_status = 'PAID'

    GROUP BY
        p.product_id,
        p.product_name,
        c.category_id,
        c.category_name
),
RankedProducts AS (
    SELECT *,
        ROW_NUMBER() OVER (
            PARTITION BY category_id
            ORDER BY total_sales DESC, product_id
        ) AS sales_rank

    FROM ProductSales
)

SELECT *
FROM RankedProducts
WHERE sales_rank <= 3
ORDER BY category_id, sales_rank;





USE RetailDB;

WITH MonthlySales AS (
    SELECT
        p.product_id,
        p.product_name,
        DATE_FORMAT(o.order_date, '%Y-%m') AS sales_month,
        SUM(oi.quantity * oi.unit_price) AS total_sales
    FROM Products p
    JOIN OrderItems oi
        ON p.product_id = oi.product_id
    JOIN Orders o
        ON oi.order_id = o.order_id
    WHERE o.payment_status = 'PAID'
    GROUP BY
        p.product_id,
        p.product_name,
        DATE_FORMAT(o.order_date, '%Y-%m')
),
SalesComparison AS (
    SELECT *,
        LAG(total_sales) OVER (
            PARTITION BY product_id
            ORDER BY sales_month
        ) AS previous_month_sales,

        LEAD(total_sales) OVER (
            PARTITION BY product_id
            ORDER BY sales_month
        ) AS next_month_sales

    FROM MonthlySales
)

SELECT *,
    total_sales - previous_month_sales AS sales_change,

    ROUND(
        (total_sales - previous_month_sales) * 100.0
        / NULLIF(previous_month_sales, 0), 2
    ) AS growth_percentage

FROM SalesComparison
ORDER BY product_id, sales_month;