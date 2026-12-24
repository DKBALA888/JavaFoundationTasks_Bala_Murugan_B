CREATE DATABASE bank_db;

USE bank_db;


CREATE TABLE branches (
    branch_id INT PRIMARY KEY,
    branch_name VARCHAR(100),
    city VARCHAR(50)
);


CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    phone VARCHAR(15)
);


CREATE TABLE loans (
    loan_id INT PRIMARY KEY,
    customer_id INT,
    branch_id INT,
    loan_amount DECIMAL(12,2),
    outstanding_amount DECIMAL(12,2),
    interest_rate DECIMAL(5,2),
    loan_date DATE,
    status VARCHAR(30),
    overdue_installments INT,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (branch_id) REFERENCES branches(branch_id)
);


CREATE TABLE repayments (
    repayment_id INT PRIMARY KEY,
    loan_id INT,
    repayment_date DATE,
    amount_paid DECIMAL(12,2),
    FOREIGN KEY (loan_id) REFERENCES loans(loan_id)
);


CREATE TABLE guarantors (
    guarantor_id INT PRIMARY KEY,
    loan_id INT,
    guarantor_customer_id INT,
    FOREIGN KEY (loan_id) REFERENCES loans(loan_id),
    FOREIGN KEY (guarantor_customer_id) REFERENCES customers(customer_id)
);


SHOW TABLES;


INSERT INTO branches VALUES
(1, 'Chennai Main Branch', 'Chennai'),
(2, 'Coimbatore Branch', 'Coimbatore'),
(3, 'Madurai Branch', 'Madurai'),
(4, 'Salem Branch', 'Salem'),
(5, 'Trichy Branch', 'Trichy');


INSERT INTO customers VALUES
(101, 'Akash', 'Kumar', '9876543210'),
(102, 'Ravi', 'Raj', '9876543211'),
(103, 'Priya', 'Devi', '9876543212'),
(104, 'Arun', 'Kumar', '9876543213'),
(105, 'Karthik', 'S', '9876543214'),
(106, 'Divya', 'R', '9876543215');


INSERT INTO loans VALUES
(1001, 101, 1, 500000, 300000, 8.5, '2025-01-10', 'Active', 4),
(1002, 102, 2, 300000, 200000, 9.0, '2025-02-15', 'Active', 1),
(1003, 101, 2, 400000, 250000, 8.0, '2025-03-20', 'Active', 0),
(1004, 103, 3, 600000, 450000, 9.5, '2025-04-05', 'Active', 5),
(1005, 104, 1, 250000, 150000, 8.5, '2025-05-12', 'Active', 2),
(1006, 105, 3, 700000, 500000, 10.0, '2025-06-18', 'Active', 4),
(1007, 102, 2, 200000, 100000, 8.0, '2025-07-22', 'Active', 0),
(1008, 103, 1, 350000, 250000, 9.0, '2025-08-10', 'Active', 3);


INSERT INTO repayments VALUES
(1, 1001, '2026-12-20', 10000),
(2, 1001, '2026-10-15', 12000),
(3, 1002, '2026-12-10', 8000),
(4, 1003, '2026-08-15', 9000),
(5, 1004, '2026-07-20', 15000),
(6, 1005, '2026-12-01', 7000),
(7, 1006, '2026-09-10', 14000),
(8, 1007, '2026-11-25', 6000);


INSERT INTO guarantors VALUES
(1, 1001, 102),
(2, 1002, 103),
(3, 1003, 104),
(4, 1004, 101),
(5, 1005, 105);


SELECT * FROM branches;
SELECT * FROM customers;
SELECT * FROM loans;
SELECT * FROM repayments;
SELECT * FROM guarantors;


SELECT *
FROM loans
WHERE overdue_installments > 3;


SELECT
    c.customer_id,
    c.first_name,
    c.last_name,
    COUNT(DISTINCT l.branch_id) AS total_branches
FROM customers c
INNER JOIN loans l
    ON c.customer_id = l.customer_id
GROUP BY
    c.customer_id,
    c.first_name,
    c.last_name
HAVING COUNT(DISTINCT l.branch_id) > 1;



SELECT DISTINCT
    g.guarantor_customer_id,
    c.first_name,
    c.last_name,
    g.loan_id AS guaranteed_loan_id,
    own.loan_id AS own_loan_id
FROM guarantors g
INNER JOIN customers c
    ON g.guarantor_customer_id = c.customer_id
INNER JOIN loans own
    ON own.customer_id = g.guarantor_customer_id
INNER JOIN loans guaranteed
    ON guaranteed.loan_id = g.loan_id
WHERE own.loan_id <> guaranteed.loan_id;



SELECT
    b.branch_id,
    b.branch_name,
    b.city
FROM branches b
LEFT JOIN loans l
    ON b.branch_id = l.branch_id
WHERE l.loan_id IS NULL;


SELECT
    c.customer_id,
    c.first_name,
    c.last_name,
    l.branch_id,
    SUM(l.outstanding_amount) AS total_exposure
FROM customers c
INNER JOIN loans l
    ON c.customer_id = l.customer_id
GROUP BY
    c.customer_id,
    c.first_name,
    c.last_name,
    l.branch_id
HAVING SUM(l.outstanding_amount) > (
    SELECT AVG(customer_total)
    FROM (
        SELECT SUM(l2.outstanding_amount) AS customer_total
        FROM loans l2
        WHERE l2.branch_id = l.branch_id
        GROUP BY l2.customer_id
    ) AS branch_customers
);


SELECT
    ct.customer_id,
    ct.customer_name,
    ct.branch_id,
    ct.total_exposure
FROM (
    SELECT
        c.customer_id,
        CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
        l.branch_id,
        SUM(l.outstanding_amount) AS total_exposure
    FROM customers c
    INNER JOIN loans l
        ON c.customer_id = l.customer_id
    GROUP BY
        c.customer_id,
        c.first_name,
        c.last_name,
        l.branch_id
) ct
INNER JOIN (
    SELECT
        branch_id,
        AVG(customer_exposure) AS branch_average
    FROM (
        SELECT
            customer_id,
            branch_id,
            SUM(outstanding_amount) AS customer_exposure
        FROM loans
        GROUP BY customer_id, branch_id
    ) x
    GROUP BY branch_id
) ba
    ON ct.branch_id = ba.branch_id
WHERE ct.total_exposure > ba.branch_average;


SELECT
    branch_id,
    customer_id,
    SUM(outstanding_amount) AS customer_exposure
FROM loans
GROUP BY branch_id, customer_id
ORDER BY branch_id;

SELECT
    c.customer_id,
    c.first_name,
    c.last_name
FROM customers c
WHERE EXISTS (
    SELECT 1
    FROM loans l
    WHERE l.customer_id = c.customer_id
)
AND NOT EXISTS (
    SELECT 1
    FROM loans l
    INNER JOIN repayments r
        ON l.loan_id = r.loan_id
    WHERE l.customer_id = c.customer_id
      AND r.repayment_date >= CURRENT_DATE - INTERVAL 60 DAY
);


SELECT
    b.branch_id,
    b.branch_name,
    MAX(l.loan_amount) AS highest_loan
FROM branches b
INNER JOIN loans l
    ON b.branch_id = l.branch_id
GROUP BY
    b.branch_id,
    b.branch_name
HAVING MAX(l.loan_amount) > (
    SELECT AVG(branch_max)
    FROM (
        SELECT
            MAX(loan_amount) AS branch_max
        FROM loans
        GROUP BY branch_id
    ) AS branch_totals
);


SELECT
    l.loan_id,
    c.first_name,
    c.last_name,
    b.branch_name,
    l.loan_amount,
    l.outstanding_amount,
    l.status
FROM loans l
INNER JOIN customers c
    ON l.customer_id = c.customer_id
INNER JOIN branches b
    ON l.branch_id = b.branch_id;
    

SELECT
    c.customer_id,
    c.first_name,
    c.last_name,
    COALESCE(SUM(l.outstanding_amount), 0) AS total_exposure
FROM customers c
LEFT JOIN loans l
    ON c.customer_id = l.customer_id
GROUP BY
    c.customer_id,
    c.first_name,
    c.last_name;
    
    

SELECT
    r.repayment_id,
    c.first_name,
    c.last_name,
    l.loan_id,
    r.repayment_date,
    r.amount_paid
FROM repayments r
INNER JOIN loans l
    ON r.loan_id = l.loan_id
INNER JOIN customers c
    ON l.customer_id = c.customer_id
ORDER BY r.repayment_date DESC;


SELECT
    b.branch_id,
    b.branch_name,
    COUNT(l.loan_id) AS total_loans,
    COALESCE(SUM(l.loan_amount), 0) AS total_loan_amount
FROM branches b
LEFT JOIN loans l
    ON b.branch_id = l.branch_id
GROUP BY
    b.branch_id,
    b.branch_name;
    
    

SELECT
    c.customer_id,
    c.first_name,
    c.last_name
FROM customers c
WHERE NOT EXISTS (
    SELECT 1
    FROM loans l
    WHERE l.customer_id = c.customer_id
);


SELECT
    l.loan_id,
    l.customer_id,
    l.outstanding_amount,
    (
        SELECT MAX(r.repayment_date)
        FROM repayments r
        WHERE r.loan_id = l.loan_id
    ) AS latest_repayment_date
FROM loans l;