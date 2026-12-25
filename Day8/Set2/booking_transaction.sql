CREATE DATABASE IF NOT EXISTS AirlineDB;
USE AirlineDB;

CREATE TABLE Flights (
    flight_id INT PRIMARY KEY,
    flight_name VARCHAR(100) NOT NULL,
    source VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE Passengers (
    passenger_id INT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE
) ENGINE = InnoDB;

CREATE TABLE Seats (
    seat_id INT PRIMARY KEY,
    flight_id INT NOT NULL,
    seat_number VARCHAR(10) NOT NULL,
    status ENUM('AVAILABLE', 'BOOKED')
        NOT NULL DEFAULT 'AVAILABLE',
    FOREIGN KEY (flight_id)
        REFERENCES Flights(flight_id),
    UNIQUE (flight_id, seat_number)
) ENGINE = InnoDB;

CREATE TABLE Bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_id INT NOT NULL,
    seat_id INT NOT NULL UNIQUE,
    fare DECIMAL(10,2) NOT NULL,
    booking_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (passenger_id)
        REFERENCES Passengers(passenger_id),
    FOREIGN KEY (seat_id)
        REFERENCES Seats(seat_id),
    CHECK (fare > 0)
) ENGINE = InnoDB;

show tables;


INSERT INTO Flights VALUES
(101, 'IndiGo', 'Chennai', 'Delhi'),
(102, 'Air India', 'Chennai', 'Mumbai');

INSERT INTO Passengers VALUES
(1, 'Arun', 'arun@example.com'),
(2, 'Kumar', 'kumar@example.com'),
(3, 'Ravi', 'ravi@example.com'),
(4, 'Priya', 'priya@example.com'),
(5, 'Divya', 'divya@example.com'),
(6, 'Vijay', 'vijay@example.com'),
(7, 'Ajay', 'ajay@example.com'),
(8, 'Rahul', 'rahul@example.com');

INSERT INTO Seats VALUES
(1, 101, 'A1', 'BOOKED'),
(2, 101, 'A2', 'BOOKED'),
(3, 101, 'A3', 'BOOKED'),
(4, 101, 'A4', 'BOOKED'),
(5, 101, 'A5', 'AVAILABLE'),
(6, 102, 'B1', 'BOOKED'),
(7, 102, 'B2', 'BOOKED'),
(8, 102, 'B3', 'BOOKED'),
(9, 102, 'B4', 'AVAILABLE');

INSERT INTO Bookings
(passenger_id, seat_id, fare)
VALUES
(1, 1, 8000),
(2, 2, 8000),
(3, 3, 6000),
(4, 4, 4000),
(5, 6, 9000),
(6, 7, 7000),
(7, 8, 5000);


SELECT COUNT(*) FROM Bookings;


DELIMITER //

CREATE PROCEDURE BookSeat(
    IN p_passenger_id INT,
    IN p_seat_id INT,
    IN p_fare DECIMAL(10,2)
)
BEGIN
    DECLARE seat_status VARCHAR(20);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    SELECT status INTO seat_status
    FROM Seats
    WHERE seat_id = p_seat_id
    FOR UPDATE;

    IF seat_status IS NULL THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Seat does not exist';

    ELSEIF seat_status = 'BOOKED' THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Seat already booked';

    ELSEIF p_fare IS NULL OR p_fare <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid fare';

    ELSE

        INSERT INTO Bookings
        (passenger_id, seat_id, fare)
        VALUES
        (p_passenger_id, p_seat_id, p_fare);

        UPDATE Seats
        SET status = 'BOOKED'
        WHERE seat_id = p_seat_id;

        COMMIT;

        SELECT 'Booking successful' AS message;

    END IF;

END //

DELIMITER ;


CALL BookSeat(8, 9, 6000);


SELECT * FROM Seats
WHERE seat_id = 9;

SELECT * FROM Bookings
WHERE seat_id = 9;


USE AirlineDB;

START TRANSACTION;

SELECT * FROM Seats
WHERE seat_id = 5
FOR UPDATE;


USE AirlineDB;

CALL BookSeat(2, 5, 5000);



SELECT * FROM Seats
WHERE seat_id NOT IN (
    SELECT seat_id FROM Bookings
);

START TRANSACTION;

DELETE FROM Bookings
WHERE seat_id = 5;

UPDATE Seats
SET status = 'Available'
WHERE seat_id = 5;

COMMIT;


INSERT INTO Bookings
(passenger_id, seat_id, fare)
VALUES (1, 5, 5000);

UPDATE Seats
SET status = 'BOOKED'
WHERE seat_id = 5;

COMMIT;