CREATE OR REPLACE VIEW vw_prepaid_subscribers AS
SELECT
    subscriber_id,
    subscriber_name,
    mobile_number,
    balance,
    plan_id,
    validity_date
FROM Subscribers
WHERE subscriber_type = 'PREPAID';

SELECT * FROM vw_prepaid_subscribers;