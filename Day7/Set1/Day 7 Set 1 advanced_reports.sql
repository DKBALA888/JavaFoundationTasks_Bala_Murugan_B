CREATE DATABASE logistics_db;
USE logistics_db;
SHOW DATABASES;

CREATE TABLE hubs (
    hub_id INT PRIMARY KEY,
    hub_name VARCHAR(100),
    city VARCHAR(50)
);

CREATE TABLE carriers (
    carrier_id INT PRIMARY KEY,
    carrier_name VARCHAR(100)
);

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    city VARCHAR(50)
);

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    supervisor_id INT,
    FOREIGN KEY (supervisor_id)
    REFERENCES employees(employee_id)
);

CREATE TABLE shipments (
    shipment_id INT PRIMARY KEY,
    tracking_number VARCHAR(30),
    customer_id INT,
    carrier_id INT,
    origin_hub_id INT,
    destination_hub_id INT,
    expected_delivery_date DATE,
    actual_delivery_date DATE,
    shipping_cost DECIMAL(10,2),

    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id),

    FOREIGN KEY (carrier_id)
    REFERENCES carriers(carrier_id),

    FOREIGN KEY (origin_hub_id)
    REFERENCES hubs(hub_id),

    FOREIGN KEY (destination_hub_id)
    REFERENCES hubs(hub_id)
);
CREATE TABLE delivery_events (
    event_id INT PRIMARY KEY,
    shipment_id INT,
    event_type VARCHAR(50),
    event_time DATETIME,
    FOREIGN KEY (shipment_id)
    REFERENCES shipments(shipment_id)
);

SHOW TABLES;


use  logistics_db;

INSERT INTO hubs VALUES
(1,'Chennai Hub','Chennai'),
(2,'Coimbatore Hub','Coimbatore'),
(3,'Madurai Hub','Madurai'),
(4,'Salem Hub','Salem');



INSERT INTO carriers VALUES
(1,'BlueDart'),
(2,'DTDC'),
(3,'Delhivery'),
(4,'Professional Couriers');



INSERT INTO customers VALUES
(201,'Akash','Kumar','Chennai'),
(202,'Ravi','Raj','Coimbatore'),
(203,'Priya','Devi','Madurai'),
(204,'Arun','Kumar','Salem');



INSERT INTO employees VALUES
(1,'Manager','Kumar',NULL),
(2,'Ravi','Raj',1),
(3,'Priya','Devi',1),
(4,'Arun','Kumar',2);



INSERT INTO shipments VALUES
(1001,'TRK1001',201,1,1,1,DATE_SUB(CURDATE(),INTERVAL 20 DAY),DATE_SUB(CURDATE(),INTERVAL 16 DAY),500),
(1002,'TRK1002',201,2,1,2,DATE_SUB(CURDATE(),INTERVAL 18 DAY),DATE_SUB(CURDATE(),INTERVAL 17 DAY),700),
(1003,'TRK1003',201,1,2,3,DATE_SUB(CURDATE(),INTERVAL 15 DAY),DATE_SUB(CURDATE(),INTERVAL 10 DAY),900),
(1004,'TRK1004',201,3,3,4,DATE_SUB(CURDATE(),INTERVAL 12 DAY),DATE_SUB(CURDATE(),INTERVAL 12 DAY),600),
(1005,'TRK1005',202,2,1,2,DATE_SUB(CURDATE(),INTERVAL 10 DAY),DATE_SUB(CURDATE(),INTERVAL 7 DAY),800),
(1006,'TRK1006',202,2,2,3,DATE_SUB(CURDATE(),INTERVAL 9 DAY),DATE_SUB(CURDATE(),INTERVAL 5 DAY),1000),
(1007,'TRK1007',203,3,3,1,DATE_SUB(CURDATE(),INTERVAL 8 DAY),DATE_SUB(CURDATE(),INTERVAL 8 DAY),400),
(1008,'TRK1008',204,1,1,3,DATE_SUB(CURDATE(),INTERVAL 7 DAY),DATE_SUB(CURDATE(),INTERVAL 1 DAY),1200),
(1009,'TRK1009',202,1,2,4,DATE_SUB(CURDATE(),INTERVAL 6 DAY),NULL,650),
(1010,'TRK1010',203,3,3,2,DATE_SUB(CURDATE(),INTERVAL 5 DAY),DATE_SUB(CURDATE(),INTERVAL 4 DAY),550),
(1011,'TRK1011',204,2,2,1,DATE_SUB(CURDATE(),INTERVAL 4 DAY),DATE_SUB(CURDATE(),INTERVAL 1 DAY),750),
(1012,'TRK1012',201,3,1,4,DATE_SUB(CURDATE(),INTERVAL 3 DAY),DATE_SUB(CURDATE(),INTERVAL 1 DAY),850);



INSERT INTO delivery_events VALUES
(1,1001,'Shipment Picked','2026-12-10 09:00:00'),
(2,1001,'In Transit','2026-12-11 10:00:00'),
(3,1002,'Shipment Picked','2026-12-12 08:00:00'),
(4,1003,'Delayed','2026-12-14 12:00:00'),
(5,1004,'Delivered','2026-12-15 15:00:00'),
(6,1005,'In Transit','2026-12-16 11:00:00'),
(7,1006,'Delivered','2026-12-17 16:00:00'),
(8,1008,'Delayed','2026-12-18 13:00:00');

SELECT * FROM hubs;
SELECT * FROM carriers;
SELECT * FROM customers;
SELECT * FROM employees;
SELECT * FROM shipments;
SELECT * FROM delivery_events;


SELECT
    s.shipment_id,
    s.tracking_number,
    c.carrier_name,
    DATEDIFF(s.actual_delivery_date,
             s.expected_delivery_date) AS delay_days
FROM shipments s
INNER JOIN carriers c
ON s.carrier_id = c.carrier_id
WHERE s.actual_delivery_date IS NOT NULL
AND DATEDIFF(s.actual_delivery_date,
             s.expected_delivery_date) > 2;


SELECT
    h.hub_id,
    h.hub_name
FROM hubs h
LEFT JOIN shipments s
ON h.hub_id = s.origin_hub_id
WHERE s.shipment_id IS NULL;

SELECT
    s.shipment_id,
    cu.first_name,
    cu.last_name,
    c.carrier_name,
    s.shipping_cost
FROM shipments s
INNER JOIN customers cu
ON s.customer_id = cu.customer_id
INNER JOIN carriers c
ON s.carrier_id = c.carrier_id;

SELECT
    h.hub_id,
    h.hub_name,
    s.shipment_id,
    s.tracking_number
FROM shipments s
RIGHT JOIN hubs h
ON s.destination_hub_id = h.hub_id;

SELECT
    cu.customer_id,
    cu.first_name,
    cu.last_name
FROM customers cu
LEFT JOIN shipments s
ON cu.customer_id = s.customer_id
WHERE s.shipment_id IS NULL;



SELECT
    s.shipment_id,
    s.tracking_number,
    origin.hub_name AS origin_hub,
    destination.hub_name AS destination_hub
FROM shipments s
INNER JOIN hubs origin
ON s.origin_hub_id = origin.hub_id
INNER JOIN hubs destination
ON s.destination_hub_id = destination.hub_id;

SELECT
    cu.customer_id,
    CONCAT(cu.first_name,' ',cu.last_name) AS customer_name,
    s.shipment_id,
    s.tracking_number
FROM customers cu
LEFT JOIN shipments s
ON cu.customer_id = s.customer_id;

SELECT
    c.carrier_id,
    c.carrier_name,
    s.shipment_id,
    s.tracking_number
FROM shipments s
RIGHT JOIN carriers c
ON s.carrier_id = c.carrier_id;

SELECT
    customer_id,
    first_name,
    last_name
FROM customers
WHERE customer_id IN (
    SELECT customer_id
    FROM shipments
    WHERE destination_hub_id IN (
        SELECT hub_id
        FROM hubs
        WHERE city IN ('Chennai','Coimbatore','Madurai')
    )
);

SELECT
    c.customer_id,
    CONCAT(c.first_name,' ',c.last_name) AS customer_name
FROM customers c
WHERE NOT EXISTS (
    SELECT 1
    FROM hubs h
    WHERE NOT EXISTS (
        SELECT 1
        FROM shipments s
        WHERE s.customer_id = c.customer_id
        AND s.destination_hub_id = h.hub_id
    )
);

SELECT
    shipment_id,
    tracking_number,
    origin_hub_id,
    shipping_cost
FROM shipments
WHERE shipping_cost > ANY (
    SELECT shipping_cost
    FROM shipments
    WHERE origin_hub_id = 1
);
USE logistics_db;
SELECT
    shipment_id,
    tracking_number,
    origin_hub_id,
    shipping_cost
FROM shipments
WHERE shipping_cost > ALL (
    SELECT shipping_cost
    FROM shipments
    WHERE origin_hub_id = 1
);

SELECT
    c.carrier_id,
    c.carrier_name,
    AVG(
        DATEDIFF(
            s.actual_delivery_date,
            s.expected_delivery_date
        )
    ) AS average_delay
FROM carriers c
INNER JOIN shipments s
    ON c.carrier_id = s.carrier_id
WHERE s.actual_delivery_date IS NOT NULL
GROUP BY c.carrier_id, c.carrier_name
HAVING AVG(
    DATEDIFF(
        s.actual_delivery_date,
        s.expected_delivery_date
    )
) > (
    SELECT AVG(
        DATEDIFF(
            actual_delivery_date,
            expected_delivery_date
        )
    )
    FROM shipments
    WHERE actual_delivery_date IS NOT NULL
);


EXPLAIN ANALYZE
SELECT DISTINCT h.hub_id, h.hub_name
FROM hubs h
INNER JOIN shipments s
    ON h.hub_id = s.origin_hub_id;
    
    
SELECT
    h.hub_id,
    h.hub_name,
    (
        SELECT MAX(s1.shipping_cost)
        FROM shipments s1
        WHERE s1.origin_hub_id = h.hub_id
          AND s1.shipping_cost < (
              SELECT MAX(s2.shipping_cost)
              FROM shipments s2
              WHERE s2.origin_hub_id = h.hub_id
          )
    ) AS second_highest_shipping_cost
FROM hubs h;