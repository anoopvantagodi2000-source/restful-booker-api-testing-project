# Restful-Booker API — Defect / Bug Report

**Target API:** Restful-Booker (`https://restful-booker.herokuapp.com`)  
**Test Framework:** Java, REST Assured, JUnit 5, Maven  
**Test Suite:** `com.github.anoop2000.api.tests.BookingAPITest`  
**Status:** Open (Documented against public sandbox API)

---

## Summary Table

| Bug ID | Title | Endpoint | Severity | Actual Status | Expected Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **BUG-001** | Server returns `500 Internal Server Error` on empty request body | `POST /booking` | Medium | `500` | `400 Bad Request` |
| **BUG-002** | Server returns `500 Internal Server Error` when `bookingdates` is `null` | `POST /booking` | High | `500` | `400 Bad Request` |
| **BUG-003** | API allows creation of booking with empty `firstname` and `lastname` | `POST /booking` | Medium | `200` | `400 Bad Request` |
| **BUG-004** | API accepts negative `totalprice` when creating a booking | `POST /booking` | High | `200` | `400 Bad Request` |

---

## Detailed Defect Entries

### BUG-001: `500 Internal Server Error` on Empty Booking Payload
* **Endpoint:** `POST /booking`
* **Severity:** Medium
* **Test Method:** `shouldNotCreateBookingWithEmptyFields`
* **Description:** Sending a `POST /booking` request with an empty `BookingModel` (all fields unset/`null` or default) causes an unhandled server error instead of a client validation error.
* **Payload:**
  ```json
  {}
  ```
* **Expected Result:** `400 Bad Request` with a descriptive validation error message indicating required fields are missing.
* **Actual Result:** `500 Internal Server Error`.

---

### BUG-002: `500 Internal Server Error` When `bookingdates` Is `null`
* **Endpoint:** `POST /booking`
* **Severity:** High
* **Test Method:** `shouldNotCreateBookingWithEmptyBookingDate`
* **Description:** Sending a valid booking payload where `bookingdates` is `null` crashes the endpoint with a `500` error instead of validating the missing date object.
* **Payload:**
  ```json
  {
    "firstname": "Jim",
    "lastname": "Brown",
    "totalprice": 111,
    "depositpaid": true,
    "bookingdates": null,
    "additionalneeds": "Breakfast"
  }
  ```
* **Expected Result:** `400 Bad Request` indicating `bookingdates` (with valid `checkin` and `checkout` dates) is required.
* **Actual Result:** `500 Internal Server Error`.

---

### BUG-003: Empty `firstname` and `lastname` Accepted
* **Endpoint:** `POST /booking`
* **Severity:** Medium
* **Test Method:** `shouldNotCreateBookingWithEmptyFirstnameAndLastname`
* **Description:** The API accepts empty strings (`""`) for `firstname` and `lastname` and successfully creates a booking record.
* **Payload:**
  ```json
  {
    "firstname": "",
    "lastname": "",
    "totalprice": 111,
    "depositpaid": true,
    "bookingdates": {
      "checkin": "2018-01-01",
      "checkout": "2019-01-01"
    },
    "additionalneeds": "Breakfast"
  }
  ```
* **Expected Result:** `400 Bad Request` rejecting blank/empty guest name fields.
* **Actual Result:** `200 OK` (booking is created with empty names).

---

### BUG-004: Negative `totalprice` Accepted
* **Endpoint:** `POST /booking`
* **Severity:** High
* **Test Method:** `shouldNotCreateBookingWithNegativeTotalPrice`
* **Description:** The API fails to validate numeric bounds for `totalprice`, allowing bookings to be created with a negative monetary value.
* **Payload:**
  ```json
  {
    "firstname": "Jim",
    "lastname": "Brown",
    "totalprice": -10000,
    "depositpaid": true,
    "bookingdates": {
      "checkin": "2018-01-01",
      "checkout": "2019-01-01"
    },
    "additionalneeds": "Breakfast"
  }
  ```
* **Expected Result:** `400 Bad Request` rejecting negative `totalprice` values.
* **Actual Result:** `200 OK` (booking is created with `totalprice: -10000`).

---

