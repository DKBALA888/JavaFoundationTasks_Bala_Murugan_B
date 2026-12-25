# Airline Booking System -- Locking Notes

## 1. Introduction

Database locking is a concurrency control mechanism that prevents
conflicting modifications to shared data. In an airline booking system,
it ensures that two customers cannot reserve the same seat
simultaneously.

**Database:** MySQL 8.0 -- AirlineDB\
**Storage engine:** InnoDB

## 2. SELECT FOR UPDATE

`SELECT ... FOR UPDATE` performs a locking read. When an existing seat
is selected using its primary key, InnoDB acquires an exclusive record
lock. Other transactions requesting a conflicting lock must wait until
the transaction commits or rolls back. Ordinary non-locking snapshot
reads can still proceed.

## 3. Two-session experiment

Open two independent MySQL Workbench connections. This experiment
assumes seat 5 (A5) is AVAILABLE and the `BookSeat` stored procedure has
already been created.

### Session A -- Acquire the lock

``` sql
USE AirlineDB;
START TRANSACTION;
SELECT * FROM Seats
WHERE seat_id = 5
FOR UPDATE;
```

Expected result: the seat is AVAILABLE. Do not commit yet.

### Session B -- Attempt to book the same seat

``` sql
USE AirlineDB;
CALL BookSeat(2, 5, 5000);
```

Expected result: Session B waits for the lock held by Session A.

### Session A -- Complete the booking

``` sql
INSERT INTO Bookings (passenger_id, seat_id, fare)
VALUES (1, 5, 5000);

UPDATE Seats
SET status = 'BOOKED'
WHERE seat_id = 5;

COMMIT;
```

Commit before Session B reaches its lock wait timeout.

### Session B -- Booking rejected

After Session A commits, Session B acquires the lock and reads the
updated BOOKED status. The stored procedure raises an error and rolls
back its transaction.

Expected error:

``` text
Error Code: 1644. Seat already booked
```

## 4. Expected locking behaviour

  Step   Session A                   Session B
  ------ --------------------------- --------------------------------------
  1      Starts transaction          Not started
  2      Locks seat A5               Not started
  3      Holds exclusive lock        Attempts booking and waits
  4      Inserts booking             Waiting
  5      Updates seat status         Waiting
  6      Commits and releases lock   Acquires lock
  7      Booking successful          Detects BOOKED status and rolls back

## 5. Verification

``` sql
SELECT * FROM Seats WHERE seat_id = 5;
SELECT * FROM Bookings WHERE seat_id = 5;
SELECT COUNT(*) AS total_bookings
FROM Bookings WHERE seat_id = 5;
```

Expected result: seat status is BOOKED, passenger 1 owns the booking,
and total_bookings is 1.

## 6. Important locking concepts

  -----------------------------------------------------------------------
  Concept                             Explanation
  ----------------------------------- -----------------------------------
  Row-level lock                      Locks individual database records.

  Exclusive lock                      Prevents conflicting writes and
                                      locking reads.

  Lock wait                           A transaction waits for another
                                      transaction to release a
                                      conflicting lock.

  Lock timeout                        An error occurs when the configured
                                      lock wait period is exceeded.

  Deadlock                            Transactions form a cycle of
                                      dependencies while waiting for
                                      locks.

  COMMIT                              Saves changes and releases
                                      transaction locks.

  ROLLBACK                            Cancels transaction changes and
                                      releases transaction locks.

  UNIQUE constraint                   Provides additional protection
                                      against duplicate bookings for the
                                      same seat.
  -----------------------------------------------------------------------

## 7. Advantages

-   Prevents double booking.
-   Maintains data consistency.
-   Supports concurrent customer requests.
-   Ensures atomic seat reservations.
-   Prevents conflicting updates.
-   Improves reservation system reliability.

## 8. Conclusion

The experiment demonstrates how InnoDB row-level locking and SELECT FOR
UPDATE prevent simultaneous customers from booking the same seat.
Transaction management ensures that booking insertion and seat status
updates succeed or fail together. The UNIQUE constraint on
Bookings.seat_id provides an additional safeguard.

## 9. Execution evidence

The results above are expected results, not actual database execution
evidence. Run the experiment in MySQL Workbench and attach screenshots
of Session A acquiring the lock, Session B waiting, Session A
committing, Session B receiving the error, and the final booking count.
