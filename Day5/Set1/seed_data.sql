
USE retail_inventory;

INSERT INTO Suppliers
(supplier_name, supplier_phone)
VALUES
('ABC Traders','9876543210'),
('XYZ Traders','9876543211'),
('Global Suppliers','9876543212'),
('Tech World','9876543213'),
('Smart Distributors','9876543214'),
('City Enterprises','9876543215'),
('Prime Suppliers','9876543216'),
('Digital Stores','9876543217'),
('Metro Traders','9876543218'),
('National Supplies','9876543219');

INSERT INTO Categories (category_name)
VALUES
('Electronics'),('Accessories'),('Furniture'),
('Stationery'),('Clothing'),('Footwear'),
('Home Appliances'),('Sports'),('Books'),('Toys');

INSERT INTO Warehouses (warehouse_name)
VALUES
('Chennai Warehouse'),('Madurai Warehouse'),
('Coimbatore Warehouse'),('Trichy Warehouse'),
('Salem Warehouse'),('Tirunelveli Warehouse'),
('Erode Warehouse'),('Vellore Warehouse'),
('Thanjavur Warehouse'),('Dindigul Warehouse');

INSERT INTO Products
(sku, product_name, category_id, supplier_id)
VALUES
('P101','Laptop',1,1),
('P102','Wireless Mouse',2,2),
('P103','Keyboard',2,1),
('P104','Office Chair',3,3),
('P105','Notebook',4,4),
('P106','T-Shirt',5,5),
('P107','Sports Shoes',6,6),
('P108','Mixer Grinder',7,7),
('P109','Football',8,8),
('P110','Story Book',9,9);

INSERT INTO Inventory
(sku, warehouse_id, quantity, reorder_level)
VALUES
('P101',1,20,5),
('P102',2,50,10),
('P103',3,30,5),
('P104',4,15,5),
('P105',5,100,20),
('P106',6,40,10),
('P107',7,25,5),
('P108',8,18,5),
('P109',9,35,10),
('P110',10,60,15);
