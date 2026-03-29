# Movie Booking Platform

Online movie ticket booking platform for **B2B** (theatre partners) and **B2C** (end customers).

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 8 |
| Framework | Spring Boot 2.7.18 |
| ORM | Spring Data JPA / Hibernate |
| Database | H2 (in-memory, swappable to PostgreSQL/MySQL) |
| API Docs | SpringDoc OpenAPI (Swagger UI) |
| Build | Maven |

## Architecture

```
┌──────────────────────────────────────────────────┐
│                   REST API Layer                  │
│  MovieBrowseController | BookingController |      │
│  ShowManagementController                        │
├──────────────────────────────────────────────────┤
│                  Service Layer                    │
│  MovieBrowseService | BookingService |            │
│  ShowManagementService                           │
├──────────────────────────────────────────────────┤
│             Strategy Layer (Pricing)              │
│  ThirdTicketDiscountStrategy |                    │
│  AfternoonShowDiscountStrategy                   │
├──────────────────────────────────────────────────┤
│               Repository Layer (JPA)              │
├──────────────────────────────────────────────────┤
│                  H2 Database                      │
└──────────────────────────────────────────────────┘
```

## Design Patterns Used

1. **Strategy Pattern** - Pricing/discount calculation (`PricingStrategy` interface with multiple implementations). New discount rules can be added without modifying booking logic.
2. **Builder Pattern** - Entity and DTO construction via Lombok `@Builder`.
3. **Repository Pattern** - Spring Data JPA repositories abstract data access.
4. **DTO Pattern** - Separate request/response DTOs decouple API contract from domain entities.
5. **Template Method** - Spring's `@Transactional` manages transaction boundaries declaratively.

## Data Model (ER Diagram)

```
City (1) ──── (N) Theatre (1) ──── (N) Screen (1) ──── (N) Seat
                                         │
                                    (N) Show (N) ──── (1) Movie
                                         │
                                    (N) ShowSeat ──── (1) Seat
                                         │
                                    (N) Booking
```

### Key Entities
- **City** - Cities where theatres operate
- **Theatre** - Theatre venues belonging to a city (B2B partner)
- **Screen** - Individual screens within a theatre
- **Seat** - Physical seats with type (REGULAR/PREMIUM/VIP) and base price
- **Movie** - Movie catalog with language, genre, rating
- **Show** - A movie screening at a specific screen, date, and time
- **ShowSeat** - Per-show seat inventory with status and dynamic pricing (optimistic locking via `@Version`)
- **Booking** - Customer booking with discount tracking

## API Endpoints

### B2C - Browse & Book (End Customers)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/browse/theatres?movieId=&city=&date=` | Browse theatres running a movie |
| GET | `/api/v1/browse/offers?city=&theatreIds=` | Get available offers |
| POST | `/api/v1/bookings` | Book tickets |
| POST | `/api/v1/bookings/bulk` | Bulk book tickets |
| GET | `/api/v1/bookings/{ref}` | Get booking by reference |
| POST | `/api/v1/bookings/{ref}/cancel` | Cancel booking |
| POST | `/api/v1/bookings/bulk-cancel` | Bulk cancel bookings |

### B2B - Show Management (Theatre Partners)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/shows` | Create a show |
| PUT | `/api/v1/shows/{showId}` | Update show timings |
| DELETE | `/api/v1/shows/{showId}` | Delete a show |
| GET | `/api/v1/shows/theatre/{theatreId}?date=` | List shows for a theatre |
| PUT | `/api/v1/shows/seats/inventory` | Update seat inventory & pricing |

## Discount/Offer Rules

| Offer | Condition | Discount |
|-------|-----------|----------|
| Third Ticket Discount | 3+ tickets booked | 50% off every 3rd ticket |
| Afternoon Show | Show starts between 12PM-5PM | 20% off total |

Both discounts can **stack** (applied cumulatively, capped at total amount).

## How to Run

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run

# Access
# Swagger UI:  http://localhost:8080/swagger-ui.html
# H2 Console:  http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:moviebookingdb)
# API Docs:    http://localhost:8080/api-docs
```

## Sample API Calls

### Browse theatres for Inception in Mumbai today
```bash
curl "http://localhost:8080/api/v1/browse/theatres?movieId=1&city=Mumbai&date=$(date +%Y-%m-%d)"
```

### Book 3 tickets (gets 50% off on 3rd ticket)
```bash
curl -X POST http://localhost:8080/api/v1/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "showId": 1,
    "customerName": "John Doe",
    "customerEmail": "john@example.com",
    "seatIds": [1, 2, 3]
  }'
```

### Create a new show (Theatre partner)
```bash
curl -X POST http://localhost:8080/api/v1/shows \
  -H "Content-Type: application/json" \
  -d '{
    "movieId": 1,
    "screenId": 1,
    "showDate": "2026-04-01",
    "startTime": "20:00",
    "endTime": "22:30"
  }'
```

## Non-Functional Requirements Addressed

- **Concurrency**: Optimistic locking (`@Version`) on `ShowSeat` prevents double-booking
- **Extensibility**: Strategy pattern for pricing allows adding new discount rules without code changes to booking flow
- **Validation**: Bean validation on all request DTOs
- **Error Handling**: Global exception handler with consistent API response format
- **API Documentation**: Auto-generated Swagger/OpenAPI docs
- **Separation of Concerns**: Layered architecture (Controller -> Service -> Repository)
- **Data Integrity**: Transactional boundaries on write operations

## Test Coverage

7 integration tests covering:
- Browse theatres for a movie
- Book tickets with no discount
- Book with 3rd ticket discount (50% off)
- Book with afternoon discount (20% off)
- Book with both discounts stacked
- Cancel booking
- Browse offers
