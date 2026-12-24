SELECT
    r.store_id,
    SUM(rf.refund_amount) AS total_refund
FROM returns r
INNER JOIN refunds rf
    ON r.return_id = rf.return_id
GROUP BY r.store_id;


SELECT
    s.store_id,
    s.store_name,
    SUM(rf.refund_amount) AS total_refund
FROM stores s
INNER JOIN returns r
    ON s.store_id = r.store_id
INNER JOIN refunds rf
    ON r.return_id = rf.return_id
GROUP BY s.store_id, s.store_name
HAVING SUM(rf.refund_amount) > (
    SELECT AVG(store_refund)
    FROM (
        SELECT
            r2.store_id,
            SUM(rf2.refund_amount) AS store_refund
        FROM returns r2
        INNER JOIN refunds rf2
            ON r2.return_id = rf2.return_id
        GROUP BY r2.store_id
    ) AS store_totals
);
SELECT
    p.product_id,
    p.product_name,
    ROUND(
        COALESCE(r.total_returned, 0) * 100.0 / s.total_sold,
        2
    ) AS return_rate
FROM products p
INNER JOIN (
    SELECT
        product_id,
        SUM(quantity) AS total_sold
    FROM sales
    GROUP BY product_id
) s ON p.product_id = s.product_id
LEFT JOIN (
    SELECT
        product_id,
        SUM(return_quantity) AS total_returned
    FROM returns
    WHERE product_id IS NOT NULL
    GROUP BY product_id
) r ON p.product_id = r.product_id
WHERE COALESCE(r.total_returned, 0) * 100.0 / s.total_sold > (
    SELECT AVG(product_return_rate)
    FROM (
        SELECT
            COALESCE(return_totals.total_returned, 0)
            * 100.0 / sales_totals.total_sold AS product_return_rate
        FROM (
            SELECT product_id, SUM(quantity) AS total_sold
            FROM sales
            GROUP BY product_id
        ) sales_totals
        LEFT JOIN (
            SELECT product_id, SUM(return_quantity) AS total_returned
            FROM returns
            WHERE product_id IS NOT NULL
            GROUP BY product_id
        ) return_totals
            ON sales_totals.product_id = return_totals.product_id
    ) AS product_rates
);