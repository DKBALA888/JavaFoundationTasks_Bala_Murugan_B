CREATE DATABASE IF NOT EXISTS TelecomDB;
USE TelecomDB;

CREATE TABLE Plans (
    plan_id INT PRIMARY KEY,
    plan_name VARCHAR(100),
    plan_type VARCHAR(20),
    recharge_amount DECIMAL(10,2) NOT NULL,
    validity_days INT NOT NULL,
    status VARCHAR(20)
);

CREATE TABLE Subscribers (
    subscriber_id INT PRIMARY KEY,
    subscriber_name VARCHAR(100),
    mobile_number VARCHAR(15),
    subscriber_type VARCHAR(20),
    aadhaar_number VARCHAR(12),
    bank_account VARCHAR(30),
    balance DECIMAL(10,2) NOT NULL,
    plan_id INT,
    validity_date DATE,
    FOREIGN KEY (plan_id) REFERENCES Plans(plan_id)
);

CREATE TABLE RechargeHistory (
    recharge_id INT PRIMARY KEY AUTO_INCREMENT,
    subscriber_id INT NOT NULL,
    plan_id INT NOT NULL,
    amount DECIMAL(10,2),
    recharge_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (subscriber_id)
        REFERENCES Subscribers(subscriber_id),
    FOREIGN KEY (plan_id)
        REFERENCES Plans(plan_id)
);

CREATE TABLE Notifications (
    notification_id INT PRIMARY KEY AUTO_INCREMENT,
    subscriber_id INT NOT NULL,
    message VARCHAR(255),
    notification_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (subscriber_id)
        REFERENCES Subscribers(subscriber_id)
);