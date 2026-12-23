SELECT
    p.policy_id,
    CONCAT(SUBSTRING(p.policy_number, 1, 2), '********',
           SUBSTRING(p.policy_number, -4)) AS masked_policy_number,
    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
    pr.product_name,
    p.end_date,
    DATEDIFF(p.end_date, CURRENT_DATE()) AS days_to_expiry
FROM policies AS p
INNER JOIN customers AS c
    ON c.customer_id = p.customer_id
INNER JOIN products AS pr
    ON pr.product_id = p.product_id
WHERE p.end_date >= CURRENT_DATE()
  AND p.end_date <= DATE_ADD(CURRENT_DATE(), INTERVAL 30 DAY)
  AND p.status = 'ACTIVE'
ORDER BY p.end_date;

SELECT
    pr.product_id,
    pr.product_name,
    SUM(pm.premium_amount) AS total_premium,
    COUNT(pm.premium_id) AS premium_transaction_count
FROM premiums AS pm
INNER JOIN policies AS p
    ON p.policy_id = pm.policy_id
INNER JOIN products AS pr
    ON pr.product_id = p.product_id
GROUP BY pr.product_id, pr.product_name
ORDER BY total_premium DESC;

SELECT
    c.customer_id,
    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
    COUNT(p.policy_id) AS active_policy_count
FROM customers AS c
INNER JOIN policies AS p
    ON p.customer_id = c.customer_id
WHERE p.status = 'ACTIVE'
  AND p.end_date >= CURRENT_DATE()
GROUP BY c.customer_id, c.first_name, c.last_name
HAVING COUNT(p.policy_id) > 1
ORDER BY active_policy_count DESC;

SELECT
    pr.product_id,
    pr.product_name,
    COALESCE(prem.total_premium, 0) AS total_premium,
    COALESCE(clm.total_claims, 0) AS total_claims,
    CASE
        WHEN COALESCE(prem.total_premium, 0) = 0 THEN NULL
        ELSE ROUND(
            COALESCE(clm.total_claims, 0) / prem.total_premium * 100,
            2
        )
    END AS claim_ratio_pct
FROM products AS pr
LEFT JOIN (
    SELECT
        p.product_id,
        SUM(pm.premium_amount) AS total_premium
    FROM policies AS p
    INNER JOIN premiums AS pm
        ON pm.policy_id = p.policy_id
    GROUP BY p.product_id
) AS prem
    ON prem.product_id = pr.product_id
LEFT JOIN (
    SELECT
        p.product_id,
        SUM(cl.claim_amount) AS total_claims
    FROM policies AS p
    INNER JOIN claims AS cl
        ON cl.policy_id = p.policy_id
    GROUP BY p.product_id
) AS clm
    ON clm.product_id = pr.product_id
GROUP BY
    pr.product_id, pr.product_name,
    prem.total_premium, clm.total_claims
HAVING
    prem.total_premium > 0
    AND (COALESCE(clm.total_claims, 0) / prem.total_premium) > 0.60
ORDER BY claim_ratio_pct DESC;

SELECT
    p.policy_id,
    CONCAT(SUBSTRING(p.policy_number, 1, 2), '********',
           SUBSTRING(p.policy_number, -4)) AS masked_policy_number,
    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
    pr.product_name,
    p.end_date
FROM policies AS p
INNER JOIN customers AS c
    ON c.customer_id = p.customer_id
INNER JOIN products AS pr
    ON pr.product_id = p.product_id
LEFT JOIN claims AS cl
    ON cl.policy_id = p.policy_id
WHERE cl.claim_id IS NULL
ORDER BY p.policy_id;

WITH customer_premiums AS (
    SELECT
        c.customer_id,
        p.policy_id,
        pm.premium_amount,
        CASE
            WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURRENT_DATE()) < 18
                THEN 'Under 18'
            WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURRENT_DATE()) BETWEEN 18 AND 25
                THEN CONCAT('18', '-', '25')
            WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURRENT_DATE()) BETWEEN 26 AND 40
                THEN CONCAT('26', '-', '40')
            WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURRENT_DATE()) BETWEEN 41 AND 60
                THEN CONCAT('41', '-', '60')
            ELSE 'Above 60'
        END AS age_band
    FROM customers AS c
    INNER JOIN policies AS p
        ON p.customer_id = c.customer_id
    INNER JOIN premiums AS pm
        ON pm.policy_id = p.policy_id
)
SELECT
    age_band,
    ROUND(AVG(premium_amount), 2) AS average_premium,
    COUNT(DISTINCT customer_id) AS customer_count,
    COUNT(DISTINCT policy_id) AS policy_count
FROM customer_premiums
GROUP BY age_band
ORDER BY
    CASE age_band
        WHEN 'Under 18' THEN 1
        WHEN '18-25' THEN 2
        WHEN '26-40' THEN 3
        WHEN '41-60' THEN 4
        ELSE 5
    END;

WITH RECURSIVE months AS (
    SELECT
        DATE_SUB(
            DATE_SUB(CURRENT_DATE(), INTERVAL DAYOFMONTH(CURRENT_DATE()) - 1 DAY),
            INTERVAL 11 MONTH
        ) AS month_start
    UNION ALL
    SELECT DATE_ADD(month_start, INTERVAL 1 MONTH)
    FROM months
    WHERE month_start < DATE_SUB(
        CURRENT_DATE(),
        INTERVAL DAYOFMONTH(CURRENT_DATE()) - 1 DAY
    )
),
month_product_grid AS (
    SELECT
        m.month_start,
        pr.product_id,
        pr.product_name
    FROM months AS m
    CROSS JOIN products AS pr
)
SELECT
    DATE_FORMAT(g.month_start, '%Y-%m') AS report_month,
    g.product_id,
    g.product_name,
    COUNT(p.policy_id) AS new_policy_count
FROM month_product_grid AS g
LEFT JOIN policies AS p
    ON p.product_id = g.product_id
   AND p.start_date >= g.month_start
   AND p.start_date < DATE_ADD(g.month_start, INTERVAL 1 MONTH)
GROUP BY g.month_start, g.product_id, g.product_name
ORDER BY g.month_start, g.product_name;

SELECT
    a.agent_id,
    CONCAT(a.first_name, ' ', a.last_name) AS agent_name,
    SUM(pm.premium_amount) AS total_premium,
    COUNT(pm.premium_id) AS premium_transaction_count
FROM agents AS a
INNER JOIN policies AS p
    ON p.agent_id = a.agent_id
INNER JOIN premiums AS pm
    ON pm.policy_id = p.policy_id
GROUP BY a.agent_id, a.first_name, a.last_name
ORDER BY total_premium DESC
LIMIT 5;
