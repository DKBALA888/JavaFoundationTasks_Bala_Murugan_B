CREATE DATABASE IF NOT EXISTS BankingDB;
USE BankingDB;

CREATE TABLE Accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL,
    status ENUM('ACTIVE', 'INACTIVE', 'BLOCKED')
        DEFAULT 'ACTIVE' NOT NULL,
    CHECK (balance >= 0)
) ENGINE = InnoDB;

CREATE TABLE Transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    account_id INT NOT NULL,
    transaction_type ENUM('DEBIT', 'CREDIT', 'FEE'),
    amount DECIMAL(12,2) NOT NULL,
    balance_after DECIMAL(12,2) NOT NULL,
    transaction_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id)
        REFERENCES Accounts(account_id)
) ENGINE = InnoDB;
show tables;

INSERT INTO Accounts VALUES
(101, 'Arun', 10000.00, 'ACTIVE'),
(102, 'Kumar', 5000.00, 'ACTIVE'),
(103, 'Ravi', 3000.00, 'BLOCKED'),
(104, 'Priya', 8000.00, 'INACTIVE');

SELECT * FROM Accounts;

use BankingDB;
DELIMITER //

CREATE PROCEDURE TransferFunds(
    IN sender_id INT,
    IN receiver_id INT,
    IN transfer_amount DECIMAL(12,2)
)
BEGIN
    DECLARE sender_balance DECIMAL(12,2);
    DECLARE sender_status VARCHAR(20);
    DECLARE receiver_status VARCHAR(20);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    SELECT balance, status
    INTO sender_balance, sender_status
    FROM Accounts
    WHERE account_id = sender_id
    FOR UPDATE;

    SELECT status
    INTO receiver_status
    FROM Accounts
    WHERE account_id = receiver_id
    FOR UPDATE;

    IF sender_status IS NULL
       OR receiver_status IS NULL THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Account not found';

    ELSEIF sender_status != 'ACTIVE'
       OR receiver_status != 'ACTIVE' THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Account is not active';

    ELSEIF transfer_amount IS NULL
       OR transfer_amount <= 0
       OR sender_id = receiver_id THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid transfer';

    ELSEIF sender_balance < transfer_amount THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Insufficient balance';

    ELSE

        UPDATE Accounts
        SET balance = balance - transfer_amount
        WHERE account_id = sender_id;

        UPDATE Accounts
        SET balance = balance + transfer_amount
        WHERE account_id = receiver_id;

        INSERT INTO Transactions
        (account_id, transaction_type,
         amount, balance_after)
        SELECT account_id, 'DEBIT',
               transfer_amount, balance
        FROM Accounts
        WHERE account_id = sender_id;

        INSERT INTO Transactions
        (account_id, transaction_type,
         amount, balance_after)
        SELECT account_id, 'CREDIT',
               transfer_amount, balance
        FROM Accounts
        WHERE account_id = receiver_id;

        COMMIT;

        SELECT 'Transfer successful' AS message;

    END IF;
END //

DELIMITER ;

CALL TransferFunds(101, 102, 2000);

SELECT * FROM Accounts;

-- Insufficient balance
CALL TransferFunds(101, 102, 50000);

-- Blocked account
CALL TransferFunds(103, 102, 1000);

-- Inactive account
CALL TransferFunds(104, 102, 1000);

-- Invalid amount
CALL TransferFunds(101, 102, -500);

-- Account does not exist
CALL TransferFunds(101, 999, 1000);




-- Check balances before transaction
SELECT * FROM Accounts
WHERE account_id IN (101, 102);

START TRANSACTION;

-- Debit sender account
UPDATE Accounts
SET balance = balance - 1000
WHERE account_id = 101;

-- Check balance after debit
SELECT * FROM Accounts
WHERE account_id IN (101, 102);

-- Deliberate failure: invalid foreign key
INSERT INTO Transactions
(account_id, transaction_type, amount, balance_after)
VALUES (999, 'CREDIT', 1000, 1000);

-- Undo the transaction
ROLLBACK;

-- Verify final balances
SELECT * FROM Accounts
WHERE account_id IN (101, 102);

-- space


START TRANSACTION;

-- Debit sender
UPDATE Accounts
SET balance = balance - 1000
WHERE account_id = 101;

-- Credit receiver
UPDATE Accounts
SET balance = balance + 1000
WHERE account_id = 102;

-- Record debit and credit
INSERT INTO Transactions
(account_id, transaction_type, amount, balance_after)
SELECT account_id, 'DEBIT', 1000, balance
FROM Accounts WHERE account_id = 101;

INSERT INTO Transactions
(account_id, transaction_type, amount, balance_after)
SELECT account_id, 'CREDIT', 1000, balance
FROM Accounts WHERE account_id = 102;

-- Create savepoint
SAVEPOINT transfer_completed;

-- Deduct transaction fee
UPDATE Accounts
SET balance = balance - 50
WHERE account_id = 101;

INSERT INTO Transactions
(account_id, transaction_type, amount, balance_after)
SELECT account_id, 'FEE', 50, balance
FROM Accounts WHERE account_id = 101;

-- Check balance after fee
SELECT * FROM Accounts
WHERE account_id IN (101, 102);

-- Cancel only the fee
ROLLBACK TO SAVEPOINT transfer_completed;

-- Retain the funds transfer
COMMIT;

SELECT * FROM Accounts
WHERE account_id IN (101, 102);

