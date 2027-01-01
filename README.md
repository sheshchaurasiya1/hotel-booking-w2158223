# Hotel Booking API

Coursework for 5COSC019W Object Oriented Programming.

Shesh Kumar Chaurasiya (w2158223)

This is a Spring Boot REST API for managing hotels, rooms, guests and bookings. My domain is Hotel Bookings with Variant A (seasonal rates).

## How to run

You need Java 21.

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080/swagger-ui.html

To run the tests:

```bash
./mvnw test
```

## Booking rules

- Check-out must be after check-in.
- The same room cannot be booked twice for overlapping dates.
- If any night is in June, July, August or December, the price of the whole stay is multiplied by 1.25.

## Room prices per night

- Single: base rate
- Double: base rate + 25
- Suite: base rate x 1.5

## Extra feature

The API can give a refund quote before a booking is cancelled:

- 7 or more days before check-in: 100%
- 2 to 6 days: 50%
- Less than 2 days: nothing

## Endpoints

- `/hotels`, `/rooms`, `/guests`, `/bookings`: list and create
- Add `/{id}` to any of these to view, update or delete one
- `/hotels/{id}/rooms`: rooms in a hotel
- `/rooms?type=SUITE`: search by room type
- `/bookings/summary`: total bookings and revenue
- `/bookings/{id}/cancellation-quote`: refund quote

Data is stored in memory, so changes are lost when the application stops.git status