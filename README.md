# ✈️ Flight Reservation System (Java)

## Overview
This is a console-based Flight Reservation System implemented using plain Java (Java 11+).
The application allows users to:
- Search for available flights by destination and date
- Book seats on a flight
- View all reservations made during the session

The system uses in-memory data structures and does not persist data after the application stops, as per the exercise requirements.

---

## Technology Stack
- **Java 21**
- **Maven**
- **JUnit 5** (unit testing)
- **Console-based UI**

No external frameworks (Spring Boot, databases) are used to keep the implementation lightweight and focused on core Java and OOP principles.

---

## How to Run the Application

### Prerequisites
- Java 11 or higher
- Maven installed

### Steps

1. **Clone the repository:**
   ```bash
   git clone <your-github-repo-url>
   cd flight-reservation-system

2.  **Build the project:**

    ```bash
    mvn clean install
    ```

3.  **Run the application:**

    ```bash
    mvn exec:java -Dexec.mainClass="ui.ConsoleApp"
    ```

    *(Alternatively, run `ConsoleApp.java` directly from your IDE.)*

-----

## Application Features

### 🔍 Search Flights

- Search for available flights by destination and date.
- Only flights with available seats are returned.

### 🎟️ Book Flights

- Book a specific number of seats for a selected flight.
- Booking fails if requested seats exceed available seats.
- Seat availability is updated only after a successful booking.

### 📋 View Reservations

- View all reservations made during the application session.

### 🏙️ Seed Data

The application is initialized with sample flights to popular US destinations to provide a realistic dataset for testing:

- New York
- Chicago
- Los Angeles
- San Francisco
- Seattle
- Dallas
- Atlanta
- Miami
- Las Vegas
- Boston

-----

## Project Structure

```text
flight-reservation-system
├── src
│   ├── main
│   │   └── java
│   │       ├── model
│   │       │   ├── Flight.java
│   │       │   └── Reservation.java
│   │       ├── repository
│   │       │   └── FlightRepository.java
│   │       ├── service
│   │       │   └── FlightService.java
│   │       └── ui
│   │           └── ConsoleApp.java
│   └── test
│       └── java
│           └── service
│               └── service.FlightServiceTest.java
├── pom.xml
└── README.md
```

-----

## Unit Testing

Unit tests are implemented for the `FlightService` class.

**Tests cover:**

- Successful flight booking
- Booking failure due to insufficient seats
- Searching flights by destination and date

**Run tests using:**

```bash
mvn test
```

-----

## Design Decisions

- **Plain Java:** Used instead of Spring Boot to keep the solution simple and aligned with the console-based requirement.
- **Separation of Concerns:** Clear separation between model, repository, service, and UI layers.
- **Service Layer:** Business logic is isolated here to ensure maintainability and testability.

-----

## Real-World Considerations

In a production-grade system, the following enhancements would be considered:

- Thread-safe booking to handle concurrent users.
- Persistent storage using a relational or NoSQL database.
- REST APIs instead of console-based interaction.
- Authentication and authorization.
- Logging, monitoring, and centralized error handling.

-----

## Assumptions

- The application is intended for **single-user execution**.
- Data is stored **in-memory** and reset on application restart.
- Flight searches are performed for the **current date**.
- Concurrency is not handled in this version.

-----

## Author

**Yaseen Mohammad**, Software Developer
