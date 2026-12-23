
USE Bank_Account_Management;

INSERT INTO Customer (customer_name, address)
VALUES
('Arun Kumar', 'Coimbatore'),
('Bala Murugan', 'Tenkasi'),
('Priya Sharma', 'Chennai'),
('Karthik Raj', 'Madurai'),
('Divya', 'Trichy');

INSERT INTO Branch (branch_name)
VALUES
('Coimbatore Main Branch'),
('Chennai Branch'),
('Madurai Branch');

INSERT INTO Relationship_Manager (manager_name)
VALUES
('Ramesh'),
('Suresh'),
('Meena');


INSERT INTO Account
(account_number, account_type, customer_id, branch_id, manager_id, balance, opened_on)
VALUES
('ACC1001', 'Savings', 1, 1, 1, 25000.00, '2026-01-15'),
('ACC1002', 'Current', 2, 1, 1, 50000.00, '2026-02-10'),
('ACC1003', 'Savings', 3, 2, 2, 15000.00, '2026-04-20'),
('ACC1004', 'Current', 4, 3, 3, 75000.00, '2026-07-05'),
('ACC1005', 'Savings', 5, 2, 2, 30000.00, '2026-09-12');

SELECT * FROM Customer;
SELECT * FROM Branch;
SELECT * FROM Relationship_Manager;
SELECT * FROM Account;
