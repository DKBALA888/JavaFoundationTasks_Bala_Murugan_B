Set 1 – Retail Inventory Management
Business Scenario	A retailer keeps stock in a single spreadsheet (SKU, product name, category, supplier name, supplier phone, warehouse, quantity, reorder level).
Tasks	1.	Normalise the spreadsheet to 3NF, list the insert, update and delete anomalies in the original and draw the ER diagram.
2.	Write the MySQL script that creates the schema with InnoDB tables, primary keys, foreign keys, UNIQUE, CHECK (quantity >= 0), DEFAULT and referential actions (ON DELETE RESTRICT / ON UPDATE CASCADE).
3.	Insert at least 10 rows per table; demonstrate four deliberately failing inserts (duplicate key, missing parent, negative quantity, NULL in a mandatory column).
4.	Use UPDATE and DELETE with WHERE to correct a supplier phone number and remove discontinued SKUs; show the SELECT before and after.
5.	Explore the system databases (information_schema, mysql, performance_schema, sys) and list the tables of your schema from information_schema with their engine and row count.
Deliverables	schema.sql, seed_data.sql, the ER diagram and the failing-insert evidence.


Project Structure

Retail-Inventory-Management/
│
├── index.md
├── schema.sql
├── seed_data.sql
├── ER_Diagram.png
└── failing-insert-evidence/
    └── screenshots
└── Explore the system databases 
    └── screenshots
