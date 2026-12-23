CREATE DATABASE if not exists Hospital_Management;

USE Hospital_Management;

SHOW DATABASES;


USE Hospital_Management;

-- 1. Create Department table
CREATE TABLE Department (
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE
);

-- 2. Create Patient table
CREATE TABLE Patient (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL
);

-- 3. Create Doctor table
CREATE TABLE Doctor (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_name VARCHAR(100) NOT NULL,
    department_id INT NOT NULL,
    CONSTRAINT fk_doctor_department
        FOREIGN KEY (department_id)
        REFERENCES Department(department_id)
);
CREATE TABLE Visit (
    visit_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    visit_date DATE NOT NULL,
    diagnosis VARCHAR(255),
    prescription TEXT,
    CONSTRAINT fk_visit_patient
        FOREIGN KEY (patient_id)
        REFERENCES Patient(patient_id),
    CONSTRAINT fk_visit_doctor
        FOREIGN KEY (doctor_id)
        REFERENCES Doctor(doctor_id)
);

-- 5. Create Billing table
CREATE TABLE Billing (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    visit_id INT NOT NULL UNIQUE,
    bill_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN',
    CONSTRAINT fk_billing_visit
        FOREIGN KEY (visit_id)
        REFERENCES Visit(visit_id),
    CONSTRAINT chk_bill_amount
        CHECK (bill_amount >= 0),
    CONSTRAINT chk_bill_status
        CHECK (status IN ('OPEN', 'PAID', 'CANCELLED'))
);

-- Verify all five tables
SHOW TABLES;
