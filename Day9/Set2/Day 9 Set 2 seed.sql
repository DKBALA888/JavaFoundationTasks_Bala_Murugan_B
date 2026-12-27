INSERT INTO Customers VALUES
(1, 'Arun', 'arun@example.com', '9000000001',
 '000000000001', 'TEST001'),
(2, 'Kumar', 'kumar@example.com', '9000000002',
 '000000000002', 'TEST002'),
(3, 'Priya', 'priya@example.com', '9000000003',
 '000000000003', 'TEST003');

INSERT INTO Policies VALUES
(101, 1, 'Health', 10000, 10000,
 CURDATE() + INTERVAL 15 DAY, 'PAID', 'ACTIVE'),

(102, 2, 'Vehicle', 8000, 8000,
 CURDATE() + INTERVAL 20 DAY, 'PAID', 'ACTIVE'),

(103, 3, 'Life', 15000, 15000,
 CURDATE() - INTERVAL 10 DAY, 'UNPAID', 'ACTIVE'),

(104, 1, 'Vehicle', 6000, 6000,
 CURDATE() - INTERVAL 5 DAY, 'UNPAID', 'ACTIVE'),

(105, 2, 'Health', 12000, 12000,
 CURDATE() + INTERVAL 60 DAY, 'PAID', 'ACTIVE');

INSERT INTO Claims
(policy_id, claim_amount, claim_status)
VALUES
(102, 5000, 'PENDING'),
(105, 3000, 'APPROVED');