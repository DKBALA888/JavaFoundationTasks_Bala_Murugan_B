# ACID Properties -- Online Retail Stock Reservation System

## 1. Introduction

ACID stands for Atomicity, Consistency, Isolation and Durability. These
properties ensure reliable database transactions involving stock
reservation, order creation and payment confirmation.

## 2. Atomicity

All operations in a transaction must succeed together or be rolled back
together.

**Example:** A customer orders two laptops and 100 headphones, but only
10 headphones are available. The laptop reservation is also cancelled.

``` sql
CALL ReserveStock(1, 101, 2, 103, 100, TRUE);
```

  Operation                        Laptop stock   Headphones stock
  ------------------------------ -------------- ------------------
  Before transaction                         20                 10
  Reserve laptops                            18                 10
  Headphones reservation fails               18                 10
  After rollback                             20                 10

**Result:** No incomplete order or reservation is saved.

## 3. Consistency

Transactions must preserve database constraints and business rules.

**Example:** Stock must never become negative. The Products table has a
`CHECK (stock >= 0)` constraint.

``` sql
UPDATE Products
SET stock = stock - 100
WHERE product_id = 103;
```

**Expected result:** Error 3819 (check constraint violation), assuming
the stock is 10 and MySQL 8.0.16 or later is used. Stock remains
unchanged.

## 4. Isolation

Concurrent transactions must not interfere with one another incorrectly.

**Example:** Two customers attempt to reserve the last laptop.

``` sql
UPDATE Products
SET stock = stock - 1
WHERE product_id = 101 AND stock >= 1;
```

  Step   Session A                Session B
  ------ ------------------------ ----------------------
  1      Starts transaction       Starts transaction
  2      Reserves last laptop     Attempts reservation
  3      Holds row lock           Waits for lock
  4      Commits                  Rechecks stock
  5      Successful reservation   Zero rows updated

The reservation procedure checks ROW_COUNT() and rolls back when no
stock is available. Only one customer can reserve the last laptop.

## 5. Durability

Committed changes survive database crashes or restarts under normal
durable InnoDB settings.

**Example:** A customer successfully purchases two laptops and three
mobiles.

``` sql
CALL ReserveStock(1, 101, 2, 102, 3, TRUE);
```

After the procedure commits, restart the test MySQL server and verify:

``` sql
SELECT * FROM Orders;
SELECT * FROM OrderItems;
SELECT * FROM Products;
```

**Expected result:** The confirmed order, order lines and updated stock
remain stored.

## 6. Non-transactional table demonstration

MyISAM does not support transaction rollback. If stock is stored in a
MyISAM table, a failed payment can leave stock reduced even though the
order is cancelled.

``` sql
USE RetailDB;

CREATE TABLE NonTransactionalStock (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    stock INT
) ENGINE = MyISAM;

INSERT INTO NonTransactionalStock
VALUES (101, 'Laptop', 20);

START TRANSACTION;

UPDATE NonTransactionalStock
SET stock = stock - 5
WHERE product_id = 101;

SELECT * FROM NonTransactionalStock;

-- Simulate payment failure
ROLLBACK;
SHOW WARNINGS;

SELECT * FROM NonTransactionalStock;
```

### Expected output

    product_id product_name     stock
  ------------ -------------- -------
           101 Laptop              15

MySQL may display warning 1196: Some non-transactional changed tables
couldn't be rolled back.

  Operation             InnoDB   MyISAM
  ------------------- -------- --------
  Initial stock             20       20
  After reservation         15       15
  After rollback            20       15

**Property violated:** Atomicity. The stock change cannot be undone,
which can also cause inconsistency between stock and successful orders.

## 7. Storage engine comparison

  Feature                          InnoDB      MyISAM
  -------------------------------- ----------- ---------------
  Transactions                     Supported   Not supported
  Rollback                         Supported   Not supported
  Savepoints                       Supported   Not supported
  Foreign keys                     Supported   Not supported
  Locking                          Row-level   Table-level
  Transactional stock management   Suitable    Not suitable

## 8. Conclusion

ACID properties prevent incomplete orders, negative stock, overselling
and loss of committed data. InnoDB is suitable for reliable stock
reservation because it supports transactions and rollback, unlike
MyISAM.

**Note:** These are expected results, not actual execution evidence.
Initial stock values are illustrative and depend on previously executed
orders. Run the examples on a test database and capture MySQL Workbench
screenshots for submission.
