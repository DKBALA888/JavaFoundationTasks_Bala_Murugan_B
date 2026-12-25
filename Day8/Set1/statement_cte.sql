USE BankingDB;

SET @month_start = '2026-12-01';

WITH StatementCTE AS (
    SELECT
        transaction_id,
        account_id,
        transaction_date,
        transaction_type,
        amount,
        balance_after,

        LAG(balance_after) OVER (
            PARTITION BY account_id
            ORDER BY transaction_date, transaction_id
        ) AS prior_balance

    FROM Transactions
),
MonthlyStatement AS (
    SELECT
        ROW_NUMBER() OVER (
            PARTITION BY account_id
            ORDER BY transaction_date, transaction_id
        ) AS serial_no,

        account_id,
        transaction_date,
        transaction_type,
        amount,

        COALESCE(
            prior_balance,
            CASE
                WHEN transaction_type = 'CREDIT'
                THEN balance_after - amount
                ELSE balance_after + amount
            END
        ) AS previous_balance,

        balance_after AS current_balance

    FROM StatementCTE

    WHERE transaction_date >= @month_start
      AND transaction_date <
          DATE_ADD(@month_start, INTERVAL 1 MONTH)
)

SELECT *
FROM MonthlyStatement
ORDER BY account_id, serial_no;


SELECT @@autocommit;

SET autocommit = 1;

UPDATE Accounts
SET balance = balance + 500
WHERE account_id = 101;

ROLLBACK;

SELECT balance FROM Accounts
WHERE account_id = 101;







SET autocommit = 0;

UPDATE Accounts
SET balance = balance + 500
WHERE account_id = 101;

SELECT balance FROM Accounts
WHERE account_id = 101;

ROLLBACK;

SELECT balance FROM Accounts
WHERE account_id = 101;

SET autocommit = 1;



USE BankingDB;

SET SESSION TRANSACTION ISOLATION LEVEL
READ COMMITTED;

START TRANSACTION;

SELECT balance FROM Accounts
WHERE account_id = 101;




USE BankingDB;

START TRANSACTION;

UPDATE Accounts
SET balance = balance + 1000
WHERE account_id = 101;

COMMIT;



SELECT balance FROM Accounts
WHERE account_id = 101;

COMMIT;



SET SESSION TRANSACTION ISOLATION LEVEL
REPEATABLE READ;

START TRANSACTION;

SELECT balance FROM Accounts
WHERE account_id = 101;



START TRANSACTION;

UPDATE Accounts
SET balance = balance + 1000
WHERE account_id = 101;

COMMIT;


SELECT balance FROM Accounts
WHERE account_id = 101;


COMMIT;

SELECT balance FROM Accounts
WHERE account_id = 101;