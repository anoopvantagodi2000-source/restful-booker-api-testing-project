# Restful-Booker API Test Automation

An automated API test suite for the [Restful-Booker](https://restful-booker.herokuapp.com) API built with **Java**, **REST Assured**, **JUnit 5**, and **Maven**. It follows a layered service-object and POJO model architecture covering CRUD operations, authentication, negative/boundary cases, and defect documentation.

## Tech Stack
- **Language:** Java
- **API Testing:** REST Assured
- **Test Runner & Assertions:** JUnit 5
- **Build Tool:** Maven
- **Target API:** `https://restful-booker.herokuapp.com`

## Project Structure
```text
.
├── Bug-Report.md
├── pom.xml
├── README.md
└── src
    └── test
        └── java
            └── com
                └── github
                    └── anoop2000
                        ├── api
                        │   └── tests
                        │       ├── AuthAPITest.java
                        │       └── BookingAPITest.java
                        ├── model
                        │   ├── requests
                        │   │   └── AuthBodyRequestModel.java
                        │   ├── response
                        │   │   ├── GetBookingResponse.java
                        │   │   ├── PostBookingResponse.java
                        │   │   └── SignupResponseModel.java
                        │   └── util
                        │       ├── BookingDateModel.java
                        │       └── BookingModel.java
                        └── services
                            ├── AuthServices.java
                            ├── BaseService.java
                            └── BookingServices.java
```

## Test Coverage

### Authentication (`AuthAPITest`)
- `POST /auth` — Token generation for protected endpoints (`PUT`, `DELETE`).

### Bookings (`BookingAPITest`)
- **GET `/booking`** — Retrieve all booking IDs.
- **GET `/booking/{id}`** — Retrieve a specific booking by ID; negative test for invalid ID (`404`).
- **POST `/booking`** — Create a valid booking; negative/boundary tests for empty payload, `null` booking dates, empty names, and negative `totalprice`.
- **PUT `/booking/{id}`** — Update an existing booking using a valid auth token.
- **DELETE `/booking/{id}`** — Delete with valid ID and valid token (`201`); negative tests for invalid ID and/or invalid token (`403` / `405`).

## Discovered Defects
Defects found during negative and boundary testing against the Restful-Booker API are documented in [Bug-Report.md](./Bug-Report.md).

## Getting Started

### Prerequisites
- Java (JDK 11+)
- Maven (or an IDE like IntelliJ IDEA with bundled Maven)

### Run Tests via Maven
```bash
# Run the full test suite
mvn test

# Run a specific test class
mvn test -Dtest=AuthAPITest
mvn test -Dtest=BookingAPITest
```

### Run Tests via IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA and let it sync `pom.xml`.
2. Right-click `src/test/java/com/github/anoop2000/api/tests` (or an individual test class) and select **Run**.