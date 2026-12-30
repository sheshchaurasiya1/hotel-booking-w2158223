# Hotel Booking API — 5COSC019W Coursework

**Student Name:** Shesh Kumar Chaurasiya  
**Student ID:** `w2158223`  
**Module:** 5COSC019W Object Oriented Programming (2026/27)  
**Allocation:** Domain 3 — Hotel Bookings | Variant A — Seasonal Rates  
**Personal Extension (F9):** Tiered Cancellation & Refund Policy (`CancellationPolicyService`)

## Run & Test

```bash
./mvnw test
./mvnw spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Configured Business Rules (`src/main/resources/application.properties`)

- `hotel.pricing.peak-multiplier=1.25`
- `hotel.pricing.peak-months=JUNE,JULY,AUGUST,DECEMBER`
- `hotel.cancellation.free-days-threshold=7` (100% refund)
- `hotel.cancellation.partial-days-threshold=2` (50% refund)
- `hotel.cancellation.partial-refund-rate=0.50`

## Endpoints

| Resource | Method | Path | Description |
| :--- | :--- | :--- | :--- |
| Hotels | GET | `/hotels` | List all hotels |
| Hotels | GET | `/hotels/{id}` | Get hotel by ID (`404` if missing) |
| Hotels | GET | `/hotels/{id}/rooms` | List rooms for a hotel (F5 one-to-many) |
| Hotels | POST | `/hotels` | Create hotel (`201`) |
| Hotels | PUT | `/hotels/{id}` | Update hotel |
| Hotels | DELETE | `/hotels/{id}` | Delete hotel (`204`) |
| Rooms | GET | `/rooms?type=` | List/search rooms by type (F8) |
| Rooms | GET | `/rooms/{id}` | Get room by ID (`404` if missing) |
| Rooms | POST | `/rooms` | Create room (`roomType`: `SINGLE`, `DOUBLE`, `SUITE`) |
| Rooms | PUT | `/rooms/{id}` | Update room |
| Rooms | DELETE | `/rooms/{id}` | Delete room (`204`) |
| Guests | GET | `/guests` | List all guests |
| Guests | GET | `/guests/{id}` | Get guest by ID (`404` if missing) |
| Guests | POST | `/guests` | Create guest (`201`) |
| Guests | PUT | `/guests/{id}` | Update guest |
| Guests | DELETE | `/guests/{id}` | Delete guest (`204`) |
| Bookings | GET | `/bookings` | List all bookings |
| Bookings | GET | `/bookings/{id}` | Get booking by ID (`404` if missing) |
| Bookings | POST | `/bookings` | Create booking (`201` / `400` / `404` / `409`) |
| Bookings | PUT | `/bookings/{id}` | Update booking |
| Bookings | DELETE | `/bookings/{id}` | Delete booking (`204`) |
| Bookings | GET | `/bookings/summary` | Revenue & count summary (F8 Streams) |
| Bookings | GET | `/bookings/{id}/cancellation-quote?cancellationDate=` | Refund quote (F9) |
