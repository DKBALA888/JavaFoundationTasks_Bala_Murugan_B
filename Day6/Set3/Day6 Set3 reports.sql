USE telecom_db;

SELECT
    p.plan_id,
    p.plan_name,
    COALESCE(SUM(cr.duration_minutes), 0) AS total_call_minutes
FROM plans p
LEFT JOIN call_records cr ON cr.plan_id = p.plan_id
GROUP BY p.plan_id, p.plan_name
ORDER BY total_call_minutes DESC;

SELECT
    s.subscriber_id,
    CONCAT(s.first_name, ' ', s.last_name) AS subscriber_name,
    s.data_limit_gb,
    COALESCE(SUM(cr.data_used_gb), 0) AS total_data_used_gb
FROM subscribers s
LEFT JOIN call_records cr ON cr.subscriber_id = s.subscriber_id
GROUP BY s.subscriber_id, s.first_name, s.last_name, s.data_limit_gb
HAVING COALESCE(SUM(cr.data_used_gb), 0) > s.data_limit_gb
ORDER BY total_data_used_gb DESC;

SELECT
    DATE_FORMAT(invoice_date, '%Y-%m') AS revenue_month,
    SUM(amount) AS total_revenue
FROM invoices
GROUP BY DATE_FORMAT(invoice_date, '%Y-%m')
ORDER BY revenue_month;

SELECT
    invoice_id,
    CONCAT(SUBSTRING(invoice_number, 1, 3), '-****-', SUBSTRING(invoice_number, -4)) AS masked_invoice_number,
    subscriber_id,
    invoice_date,
    due_date,
    DATEDIFF(CURDATE(), due_date) AS days_overdue,
    CASE
        WHEN payment_status = 'PAID' THEN 'PAID'
        WHEN DATEDIFF(CURDATE(), due_date) > 15 THEN 'OVERDUE'
        ELSE 'NOT OVERDUE'
    END AS due_date_status,
    amount
FROM invoices
WHERE payment_status <> 'PAID'
  AND DATEDIFF(CURDATE(), due_date) > 15
ORDER BY days_overdue DESC;

SELECT
    s.subscriber_id,
    CONCAT(s.first_name, ' ', s.last_name) AS subscriber_name,
    s.circle
FROM subscribers s
LEFT JOIN call_records cr ON cr.subscriber_id = s.subscriber_id
WHERE cr.call_id IS NULL
ORDER BY s.subscriber_id;

SELECT
    s.circle,
    COUNT(DISTINCT s.subscriber_id) AS subscriber_count,
    COALESCE(SUM(i.amount), 0) AS total_revenue,
    ROUND(COALESCE(SUM(i.amount), 0) / NULLIF(COUNT(DISTINCT s.subscriber_id), 0), 2) AS arpu
FROM subscribers s
LEFT JOIN invoices i ON i.subscriber_id = s.subscriber_id
GROUP BY s.circle
ORDER BY arpu DESC;

SELECT
    p.plan_id,
    p.plan_name,
    COUNT(s.subscriber_id) AS subscriber_count
FROM plans p
LEFT JOIN subscribers s ON s.current_plan_id = p.plan_id
GROUP BY p.plan_id, p.plan_name
ORDER BY subscriber_count DESC;

SELECT
    s.subscriber_id,
    CONCAT(s.first_name, ' ', s.last_name) AS subscriber_name,
    s.circle,
    COALESCE(SUM(cr.data_used_gb), 0) AS total_data_used_gb
FROM subscribers s
LEFT JOIN call_records cr ON cr.subscriber_id = s.subscriber_id
GROUP BY s.subscriber_id, s.first_name, s.last_name, s.circle
ORDER BY total_data_used_gb DESC
LIMIT 10;

SELECT
    s.subscriber_id,
    CONCAT(s.first_name, ' ', s.last_name) AS subscriber_name,
    SUM(cr.data_used_gb) AS sum_without_null_handling,
    AVG(cr.data_used_gb) AS avg_without_null_handling,
    COALESCE(SUM(cr.data_used_gb), 0) AS sum_with_coalesce,
    IFNULL(AVG(cr.data_used_gb), 0) AS avg_with_ifnull
FROM subscribers s
LEFT JOIN call_records cr ON cr.subscriber_id = s.subscriber_id
GROUP BY s.subscriber_id, s.first_name, s.last_name
ORDER BY s.subscriber_id;

SELECT
    p.plan_id,
    p.plan_name,
    s.circle,
    SUM(i.amount) AS total_revenue,
    COUNT(i.invoice_id) AS invoice_count
FROM invoices i
INNER JOIN subscribers s ON s.subscriber_id = i.subscriber_id
INNER JOIN plans p ON p.plan_id = i.plan_id
GROUP BY p.plan_id, p.plan_name, s.circle
ORDER BY p.plan_name, s.circle;
