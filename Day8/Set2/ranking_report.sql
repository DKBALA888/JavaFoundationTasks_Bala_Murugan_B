USE AirlineDB;

SELECT
    f.flight_id,
    f.flight_name,
    p.passenger_name,
    b.fare,

    RANK() OVER (
        PARTITION BY f.flight_id
        ORDER BY b.fare DESC
    ) AS fare_rank,

    DENSE_RANK() OVER (
        PARTITION BY f.flight_id
        ORDER BY b.fare DESC
    ) AS dense_fare_rank

FROM Bookings b

JOIN Passengers p
ON b.passenger_id = p.passenger_id

JOIN Seats s
ON b.seat_id = s.seat_id

JOIN Flights f
ON s.flight_id = f.flight_id

ORDER BY f.flight_id, b.fare DESC, b.booking_id;


WITH FlightRevenueCTE AS (
    SELECT
        b.booking_id,
        f.flight_id,
        f.flight_name,
        p.passenger_name,
        b.fare,

        RANK() OVER (
            PARTITION BY f.flight_id
            ORDER BY b.fare DESC
        ) AS fare_rank,

        DENSE_RANK() OVER (
            PARTITION BY f.flight_id
            ORDER BY b.fare DESC
        ) AS dense_fare_rank

    FROM Bookings b

    JOIN Passengers p
    ON b.passenger_id = p.passenger_id

    JOIN Seats s
    ON b.seat_id = s.seat_id

    JOIN Flights f
    ON s.flight_id = f.flight_id
)

SELECT
    flight_id,
    flight_name,
    passenger_name,
    fare,
    fare_rank,
    dense_fare_rank,

    SUM(fare) OVER (
        PARTITION BY flight_id
        ORDER BY fare DESC, booking_id
        ROWS BETWEEN UNBOUNDED PRECEDING
        AND CURRENT ROW
    ) AS running_revenue

FROM FlightRevenueCTE

ORDER BY flight_id, fare DESC, booking_id;



SELECT
    f.flight_id,
    f.flight_name,
    p.passenger_name,
    b.fare

FROM Bookings b

JOIN Passengers p
ON b.passenger_id = p.passenger_id

JOIN Seats s
ON b.seat_id = s.seat_id

JOIN Flights f
ON s.flight_id = f.flight_id

WHERE b.fare > (
    SELECT AVG(b2.fare)

    FROM Bookings b2

    JOIN Seats s2
    ON b2.seat_id = s2.seat_id

    WHERE s2.flight_id = s.flight_id
)

ORDER BY f.flight_id, b.fare DESC;