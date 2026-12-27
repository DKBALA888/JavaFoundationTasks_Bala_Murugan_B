CREATE DATABASE IF NOT EXISTS InsuranceDB;
USE InsuranceDB;

CREATE TABLE Customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(15),
    aadhaar_number VARCHAR(12),
    bank_account VARCHAR(30)
);

CREATE TABLE Policies (
    policy_id INT PRIMARY KEY,
    customer_id INT NOT NULL,
    policy_type VARCHAR(50),
    base_premium DECIMAL(12,2) NOT NULL,
    premium DECIMAL(12,2) NOT NULL,
    expiry_date DATE NOT NULL,
    payment_status VARCHAR(20),
    status VARCHAR(20),
    FOREIGN KEY (customer_id)
        REFERENCES Customers(customer_id)
);

CREATE TABLE Claims (
    claim_id INT PRIMARY KEY AUTO_INCREMENT,
    policy_id INT NOT NULL,
    claim_amount DECIMAL(12,2),
    claim_status VARCHAR(20),
    FOREIGN KEY (policy_id)
        REFERENCES Policies(policy_id)
);

CREATE TABLE PolicyAudit (
    audit_id INT PRIMARY KEY AUTO_INCREMENT,
    policy_id INT NOT NULL,
    action_type VARCHAR(30),
    old_status VARCHAR(20),
    new_status VARCHAR(20),
    old_premium DECIMAL(12,2),
    new_premium DECIMAL(12,2),
    audit_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (policy_id)
        REFERENCES Policies(policy_id)
);