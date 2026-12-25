# Transaction Isolation Level – Notes

**Database:** MySQL – BankingDB  
**Storage Engine:** InnoDB

## 1. Introduction

Transaction isolation is one of the four ACID properties. It controls how concurrent transactions interact when accessing the same data. In banking systems, isolation helps maintain consistent account balances.

## 2. Autocommit

Autocommit automatically commits each successful SQL statement when no explicit transaction is active.

### Autocommit enabled

```sql
USE BankingDB;
SET autocommit = 1;
UPDATE Accounts SET balance = balance + 500 WHERE account_id = 101;
ROLLBACK;
SELECT balance FROM Accounts WHERE account_id = 101;
```

**Observation:** The update cannot be undone because it has already been committed. Assuming an initial balance of 7000, the final balance is 7500.

### Autocommit disabled

```sql
SET autocommit = 0;
UPDATE Accounts SET balance = balance + 500 WHERE account_id = 101;
SELECT balance FROM Accounts WHERE account_id = 101;
ROLLBACK;
SELECT balance FROM Accounts WHERE account_id = 101;
SET autocommit = 1;
```

**Observation:** The balance temporarily becomes 8000 and returns to 7500 after rollback.

| Feature | Autocommit ON | Autocommit OFF |
|---|---|---|
| Automatic commit | Yes, outside explicit transactions | No |
| Manual commit required for ordinary updates | No | Yes |
| Rollback uncommitted changes | Within explicit transactions | Yes |

## 3. Types of isolation levels

| Isolation level | Dirty read | Non-repeatable read | Phantom read |
|---|---|---|---|
| READ UNCOMMITTED | Possible | Possible | Possible |
| READ COMMITTED | Prevented | Possible | Possible |
| REPEATABLE READ | Prevented | Prevented | Prevented for ordinary InnoDB snapshot reads |
| SERIALIZABLE | Prevented | Prevented | Prevented |

- **Dirty read:** Reading data that another transaction has not committed.
- **Non-repeatable read:** Reading the same record twice and receiving different values within a transaction.
- **Phantom read:** Repeating a query and receiving a different set of matching records due to concurrent changes.

## 4. READ COMMITTED

READ COMMITTED allows ordinary reads to see committed data. Each consistent read establishes a fresh snapshot.

Open two independent MySQL Workbench connections, Session A and Session B. Execute the following blocks in order.

### Step 1 – Session A

```sql
USE BankingDB;
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;
START TRANSACTION;
SELECT balance FROM Accounts WHERE account_id = 101;
```

### Step 2 – Session B

```sql
USE BankingDB;
START TRANSACTION;
UPDATE Accounts SET balance = balance + 1000 WHERE account_id = 101;
COMMIT;
```

### Step 3 – Session A

```sql
SELECT balance FROM Accounts WHERE account_id = 101;
COMMIT;
```

| Operation | Expected balance (INR) |
|---|---:|
| Session A – First read | 7500 |
| Session B – Committed update | 8500 |
| Session A – Second read | 8500 |

**Observation:** Session A reads the updated balance after Session B commits, demonstrating a non-repeatable read.

## 5. REPEATABLE READ

REPEATABLE READ maintains a consistent snapshot for ordinary non-locking reads within the same transaction. It is the default MySQL InnoDB isolation level.

### Step 1 – Session A

```sql
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;
START TRANSACTION;
SELECT balance FROM Accounts WHERE account_id = 101;
```

### Step 2 – Session B

```sql
START TRANSACTION;
UPDATE Accounts SET balance = balance + 1000 WHERE account_id = 101;
COMMIT;
```

### Step 3 – Session A

```sql
SELECT balance FROM Accounts WHERE account_id = 101;
COMMIT;
SELECT balance FROM Accounts WHERE account_id = 101;
```

| Operation | Expected balance (INR) |
|---|---:|
| Session A – First read | 8500 |
| Session B – Committed update | 9500 |
| Session A – Second read | 8500 |
| Session A – Read after commit | 9500 |

**Observation:** Session A continues to read the original snapshot until its transaction ends.

## 6. READ COMMITTED vs REPEATABLE READ

| Feature | READ COMMITTED | REPEATABLE READ |
|---|---|---|
| Dirty reads | Prevented | Prevented |
| Non-repeatable reads | Possible | Prevented for ordinary snapshot reads |
| Snapshot creation | Each consistent read | First consistent read in a transaction |
| Read consistency | Statement level | Transaction level |
| MySQL InnoDB default | No | Yes |

## 7. Importance in banking systems

- Prevents reading uncommitted account balances at READ COMMITTED or higher.
- Supports consistent financial reporting.
- Reduces transaction-related inconsistencies.
- Works with row-level locking and balance validation to prevent conflicting funds transfers.

## 8. Conclusion

READ COMMITTED provides access to newly committed data on subsequent reads, whereas REPEATABLE READ maintains a consistent snapshot for ordinary reads throughout a transaction. Transaction isolation, proper balance validation, row-level locking, COMMIT and ROLLBACK help ensure reliable financial transactions.

## 9. Execution evidence

The values above are expected results, assuming the transfer and savepoint demonstrations have left account 101 with a balance of 7000 INR. These scripts have not been executed against a live MySQL database. Capture actual MySQL Workbench screenshots for submission.

Run these experiments only on a disposable test database, after the monthly statement demonstration, because the test updates modify balances without creating corresponding transaction history entries.
