# Loan Payment System

## Overview

This project implements a **Loan Payment System** built with **Java and Spring Boot**.
The system manages loans and processes payments made toward those loans.

The application is designed using **clean architecture principles**, separating the **Loan** and **Payment** domains while exposing REST APIs for external interaction.

Key capabilities include:

* Creating and retrieving loans
* Recording payments against loans
* Preventing overpayments
* Automatically settling loans once fully paid

The application uses an **in-memory H2 database** for persistence and demonstrates common backend development practices such as validation, transaction management, and structured exception handling.

---

# Technology Stack

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database
* Maven
* JUnit

---

# Architecture

The application is structured into **two core domains**:

```
Loan Domain
Payment Domain
```

Each domain is separated into its own packages following typical Spring Boot layered architecture.

```
controller  -> REST API layer
service     -> business logic
repository  -> database access
entity      -> persistence models
dto         -> API request/response objects
```

Project structure:

```
com.radix.loanpaymentsystem

├── loan
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   └── dto
│
├── payment
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   └── dto
│
└── exception
```

This separation ensures clear **domain boundaries and maintainability**.

---

# Business Rules

The system enforces the following rules:

1. A loan must be created with:

   * loan amount
   * term in months

2. Payments reduce the loan’s remaining balance.

3. If a payment exceeds the remaining balance:

   * the request is rejected with an error.

4. When the remaining balance reaches **zero**, the loan is automatically marked as:

```
SETTLED
```

---

# Running the Application

## 1. Clone the Repository

```bash
git clone https://github.com/<your-username>/loan-payment-system.git
```

---

## 2. Build the Project

Using Maven:

```bash
mvn clean install
```

---

## 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

---

# H2 Database Console

The in-memory database console can be accessed at:

```
http://localhost:8080/h2-console
```

Connection settings:

```
JDBC URL: jdbc:h2:mem:loan-db
Username: sa
Password: (leave blank)
```

---

# API Endpoints

## Create Loan

POST `/loans`

Request:

```json
{
  "loanAmount": 10000,
  "term": 12
}
```

Response:

```json
{
  "loanId": 1,
  "loanAmount": 10000,
  "remainingBalance": 10000,
  "term": 12,
  "status": "ACTIVE"
}
```

---

## Get Loan

GET `/loans/{loanId}`

Example:

```
GET /loans/1
```

Response:

```json
{
  "loanId": 1,
  "loanAmount": 10000,
  "remainingBalance": 8000,
  "term": 12,
  "status": "ACTIVE"
}
```

---

## Make Payment

POST `/payments`

Request:

```json
{
  "loanId": 1,
  "paymentAmount": 2000
}
```

---

# Validation

The API validates incoming requests to ensure:

* loan amount > 0
* payment amount > 0
* term ≥ 1 month

Invalid requests return structured validation errors.

Example:

```json
{
  "message": "Validation failed",
  "status": 400,
  "errors": [
    "term: Term must be at least 1 month"
  ]
}
```

---

# Error Handling

The system implements centralized exception handling using:

```
@ControllerAdvice
```

Handled scenarios include:

* Loan not found
* Overpayment attempts
* Validation errors

---

# Unit Testing

Unit tests verify core functionality:

* Loan creation
* Payment processing
* Loan balance updates
* Overpayment prevention
* Loan settlement

Tests are written using **JUnit**.

Run tests:

```bash
mvn test
```

---

# Design Considerations

The implementation demonstrates several backend best practices:

* Clear domain separation
* DTO-based API design
* Validation at API boundaries
* Transaction management
* Structured error responses
* Clean layered architecture

---

# Author

Sumbulani Mafana

