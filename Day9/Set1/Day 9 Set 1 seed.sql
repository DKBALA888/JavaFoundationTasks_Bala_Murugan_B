INSERT INTO Products VALUES
(101, 'Laptop', 40000, 50000, 'Supplier A', 20),
(102, 'Mobile', 15000, 20000, 'Supplier B', 5),
(103, 'Headphones', 1000, 2000, 'Supplier C', 8),
(104, 'Keyboard', 800, 1500, 'Supplier D', 30),
(105, 'Mouse', 300, 600, 'Supplier E', 4);

INSERT INTO Customers VALUES
(1, 'Arun'),
(2, 'Kumar'),
(3, 'Priya');

INSERT INTO Orders
(customer_id, order_date, status)
VALUES
(1, NOW() - INTERVAL 5 DAY, 'Pending'),
(2, NOW() - INTERVAL 4 DAY, 'Pending'),
(3, NOW(), 'Completed');

INSERT INTO OrderItems
(order_id, product_id, quantity, unit_price)
VALUES
(1, 101, 1, 50000),
(2, 102, 2, 20000),
(3, 103, 1, 2000);