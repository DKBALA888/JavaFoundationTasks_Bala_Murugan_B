-- RETAIL SALES REPORTS
-- MySQL 8.0+
-- Assumed schema:
-- customers(customer_id, customer_name, city, email)
-- orders(order_id, customer_id, order_date, payment_id)
-- order_items(order_item_id, order_id, product_id, quantity, unit_price)
-- products(product_id, product_name, category)
--
-- Revenue is calculated as quantity * unit_price.
-- If your schema uses different column names, adjust them before execution.

USE Retail_Sales;

-- 1. TOP 5 PRODUCTS BY REVENUE
SELECT
    p.product_id,
    p.product_name,
    ROUND(SUM(oi.quantity * oi.unit_price), 2) AS total_revenue
FROM products AS p
JOIN order_items AS oi ON oi.product_id = p.product_id
GROUP BY p.product_id, p.product_name
ORDER BY total_revenue DESC
LIMIT 5;

-- 2. MONTH-WISE SALES
SELECT
    DATE_FORMAT(o.order_date, '%Y-%m') AS sales_month,
    ROUND(SUM(oi.quantity * oi.unit_price), 2) AS monthly_sales
FROM orders AS o
JOIN order_items AS oi ON oi.order_id = o.order_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY sales_month;

-- 3. CUSTOMERS WITH MORE THAN THREE ORDERS (HAVING)
SELECT
    c.customer_id,
    UPPER(c.customer_name) AS customer_name,
    COUNT(o.order_id) AS order_count
FROM customers AS c
JOIN orders AS o ON o.customer_id = c.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 3
ORDER BY order_count DESC, customer_name;

-- 4. AVERAGE BASKET VALUE PER CITY
-- Basket value = total value of each order; city average = average of those order totals.
SELECT
    c.city,
    ROUND(AVG(order_totals.order_value), 2) AS average_basket_value
FROM (
    SELECT
        o.order_id,
        o.customer_id,
        SUM(oi.quantity * oi.unit_price) AS order_value
    FROM orders AS o
    JOIN order_items AS oi ON oi.order_id = o.order_id
    GROUP BY o.order_id, o.customer_id
) AS order_totals
JOIN customers AS c ON c.customer_id = order_totals.customer_id
GROUP BY c.city
ORDER BY c.city;

-- 5. ORDERS WITHOUT PAYMENT (LEFT JOIN)
-- Assumes payments(payment_id, order_id, payment_date, amount) exists.
-- If payment_id is stored directly in orders, use the alternate query below.
SELECT
    o.order_id,
    o.order_date,
    c.customer_name,
    ROUND(COALESCE(SUM(p.amount), 0), 2) AS paid_amount
FROM orders AS o
JOIN customers AS c ON c.customer_id = o.customer_id
LEFT JOIN payments AS p ON p.order_id = o.order_id
GROUP BY o.order_id, o.order_date, c.customer_name
HAVING COUNT(p.payment_id) = 0
ORDER BY o.order_date;

-- Alternate for schemas where orders.payment_id references payments.payment_id:
-- SELECT o.order_id, o.order_date, c.customer_name
-- FROM orders o
-- JOIN customers c ON c.customer_id = o.customer_id
-- LEFT JOIN payments p ON p.payment_id = o.payment_id
-- WHERE p.payment_id IS NULL;

-- 6. CUSTOMERS WITH NO ORDERS
SELECT
    c.customer_id,
    CONCAT(UPPER(c.customer_name), ' - ', c.city) AS customer_display
FROM customers AS c
LEFT JOIN orders AS o ON o.customer_id = c.customer_id
WHERE o.order_id IS NULL
ORDER BY c.customer_id;

-- 7. PRODUCT-CATEGORY REVENUE SHARE
SELECT
    p.category,
    ROUND(SUM(oi.quantity * oi.unit_price), 2) AS category_revenue,
    ROUND(
        100 * SUM(oi.quantity * oi.unit_price) /
        NULLIF((SELECT SUM(oi2.quantity * oi2.unit_price)
                FROM order_items AS oi2), 0),
        2
    ) AS revenue_share_percent
FROM products AS p
JOIN order_items AS oi ON oi.product_id = p.product_id
GROUP BY p.category
ORDER BY category_revenue DESC;

-- 8. DAY WITH THE HIGHEST SALES
SELECT
    DATE_FORMAT(o.order_date, '%Y-%m-%d') AS sales_day,
    ROUND(SUM(oi.quantity * oi.unit_price), 2) AS daily_sales
FROM orders AS o
JOIN order_items AS oi ON oi.order_id = o.order_id
GROUP BY DATE(o.order_date)
ORDER BY daily_sales DESC
LIMIT 1;

-- 9. CUSTOMER-FRIENDLY OUTPUT USING STRING, DATE AND MATH FUNCTIONS
-- Demonstrates UPPER, CONCAT, DATEDIFF, DATE_FORMAT and ROUND.
SELECT
    o.order_id,
    CONCAT(UPPER(c.customer_name), ' (', c.city, ')') AS customer_display,
    DATE_FORMAT(o.order_date, '%d-%b-%Y') AS formatted_order_date,
    DATEDIFF(CURDATE(), DATE(o.order_date)) AS days_since_order,
    ROUND(SUM(oi.quantity * oi.unit_price), 2) AS order_total
FROM orders AS o
JOIN customers AS c ON c.customer_id = o.customer_id
JOIN order_items AS oi ON oi.order_id = o.order_id
GROUP BY o.order_id, c.customer_name, c.city, o.order_date
ORDER BY o.order_date DESC;

-- 10. NULL BEHAVIOUR: COUNT(*), COUNT(column), SUM and AVG
-- Example: order_items.unit_price may contain NULL values.
SELECT
    COUNT(*) AS total_item_rows,
    COUNT(unit_price) AS rows_with_price,
    SUM(unit_price) AS sum_of_non_null_prices,
    ROUND(AVG(unit_price), 2) AS average_of_non_null_prices
FROM order_items;

-- Optional controlled NULL demonstration (does not modify business tables):
SELECT
    COUNT(*) AS total_values,
    COUNT(sample_value) AS non_null_values,
    SUM(sample_value) AS sum_ignoring_null,
    AVG(sample_value) AS average_ignoring_null
FROM (
    SELECT 10.00 AS sample_value
    UNION ALL SELECT 20.00
    UNION ALL SELECT NULL
) AS null_demo;

-- WHERE vs HAVING example:
-- WHERE filters individual rows before grouping.
-- HAVING filters groups after GROUP BY has calculated aggregate values.
SELECT
    c.city,
    COUNT(o.order_id) AS number_of_orders
FROM customers AS c
JOIN orders AS o ON o.customer_id = c.customer_id
WHERE o.order_date >= '2025-01-01'
GROUP BY c.city
HAVING COUNT(o.order_id) > 3
ORDER BY number_of_orders DESC;
