
USE Hospital_Management;

-- 1. Insert Departments
INSERT INTO Department (department_name)
VALUES
('Cardiology'),
('Neurology'),
('Orthopedics'),
('General Medicine');

-- 2. Insert Patients
INSERT INTO Patient (patient_name, address)
VALUES
('Arun Kumar', 'Coimbatore'),
('Bala Murugan', 'Tenkasi'),
('Priya Sharma', 'Chennai'),
('Karthik Raj', 'Madurai'),
('Divya', 'Trichy');

-- 3. Insert Doctors
INSERT INTO Doctor (doctor_name, department_id)
VALUES
('Dr. Ramesh', 1),
('Dr. Suresh', 2),
('Dr. Meena', 3),
('Dr. Kumar', 4);

-- 4. Insert Visits
INSERT INTO Visit
(patient_id, doctor_id, visit_date, diagnosis, prescription)
VALUES
(1, 1, '2026-01-15', 'Heart checkup', 'Regular medication'),
(2, 2, '2026-02-10', 'Migraine', 'Pain relief tablets'),
(3, 3, '2026-04-20', 'Knee pain', 'Physiotherapy'),
(4, 4, '2026-07-05', 'Fever', 'Paracetamol'),
(5, 1, '2026-09-12', 'Chest pain', 'ECG and medication'),
(1, 3, '2026-10-18', 'Back pain', 'Rest and exercises');

-- 5. Insert Billing records
INSERT INTO Billing (visit_id, bill_amount, status)
VALUES
(1, 2500.00, 'PAID'),
(2, 1500.00, 'OPEN'),
(3, 3000.00, 'PAID'),
(4, 800.00, 'OPEN'),
(5, 4500.00, 'OPEN'),
(6, 2000.00, 'PAID');

-- Verify inserted records
SELECT * FROM Department;
SELECT * FROM Patient;
SELECT * FROM Doctor;
SELECT * FROM Visit;
SELECT * FROM Billing;
