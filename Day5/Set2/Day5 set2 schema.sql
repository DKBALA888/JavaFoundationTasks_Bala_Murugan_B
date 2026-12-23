
CREATE DATABASE if not exists Bank_Account_Management;
USE Bank_Account_Management;

SHOW TABLES;

CREATE TABLE Customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE Branch (
    branch_id INT AUTO_INCREMENT PRIMARY KEY,
    branch_name VARCHAR(100) NOT NULL UNIQUE
) ENGINE = InnoDB;

CREATE TABLE Relationship_Manager (
    manager_id INT AUTO_INCREMENT PRIMARY KEY,
    manager_name VARCHAR(100) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE Account (
    account_id INT AUTO_INCREMENT PRIMARY KEY,

    account_number VARCHAR(20) NOT NULL UNIQUE,

    account_type VARCHAR(20) NOT NULL,

    customer_id INT NOT NULL,

    branch_id INT NOT NULL,

    manager_id INT NOT NULL,

    balance DECIMAL(15,2) NOT NULL DEFAULT 0.00,

    opened_on DATE NOT NULL,

    CONSTRAINT chk_balance
        CHECK (balance >= 0),

    CONSTRAINT chk_account_type
        CHECK (account_type IN ('Savings', 'Current')),

    CONSTRAINT fk_account_customer
        FOREIGN KEY (customer_id)
        REFERENCES Customer(customer_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    CONSTRAINT fk_account_branch
        FOREIGN KEY (branch_id)
        REFERENCES Branch(branch_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    CONSTRAINT fk_account_manager
        FOREIGN KEY (manager_id)
        REFERENCES Relationship_Manager(manager_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE

) ENGINE = InnoDB;


SHOW TABLES;