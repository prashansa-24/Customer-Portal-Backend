# LMS Customer Portal - Backend

A **Loan Management System (LMS) Customer Portal** backend built with **Spring Boot** and **Java**. This RESTful API serves as the server-side component for a customer-facing loan management portal, enabling borrowers to view their loan information, manage profiles, track payments, and communicate with the bank.

---

## Features

- **Authentication** – Secure customer login via credential-based authentication
- **Customer Profile Management** – Retrieve and manage customer profile details
- **Loan Details** – View active loans and associated information by customer ID
- **Bank Details** – Full CRUD operations for linked bank accounts with primary account support
- **Payment Schedule** – Track upcoming EMI/installment schedules for each loan
- **Notifications** – Fetch customer-specific notifications and alerts
- **Query Management** – Customers can raise support queries and view their history
- **Global Exception Handling** – Centralized error handling with custom exceptions and structured error responses
- **CORS Configuration** – Cross-origin support for frontend integration

---

## Tech Stack

| Layer        | Technology                    |
|--------------|-------------------------------|
| Framework    | Spring Boot 2.7.4             |
| Language     | Java 8                        |
| ORM          | Spring Data JPA / Hibernate   |
| Database     | Microsoft SQL Server          |
| Build Tool   | Maven                         |
| Packaging    | WAR (deployable to JBoss/WildFly/Tomcat) |

---

## Project Structure

```
src/main/java/com/newgen/customerPortal/
├── config/                  # Configuration classes (CORS, etc.)
├── controller/              # REST API controllers
├── dto/                     # Data Transfer Objects
├── entity/                  # JPA entity models
├── exception/               # Custom exceptions & global handler
├── repository/              # Spring Data JPA repositories
└── service/                 # Business logic layer
```

---

## API Endpoints

All endpoints are prefixed with `/api/v1`.

### Authentication

| Method | Endpoint  | Description             |
|--------|-----------|-------------------------|
| POST   | `/login`  | Customer authentication |

### Customer

| Method | Endpoint                 | Description            |
|--------|--------------------------|------------------------|
| GET    | `/profile/{customerId}`  | Fetch customer profile |

### Loan

| Method | Endpoint                     | Description        |
|--------|------------------------------|--------------------|
| GET    | `/loanDetails/{customerId}`  | Fetch loan details |

### Bank Details

| Method | Endpoint                              | Description                |
|--------|---------------------------------------|----------------------------|
| GET    | `/bankDetails/{customerId}`           | Fetch bank accounts        |
| POST   | `/bankDetails`                        | Add a new bank account     |
| PUT    | `/bankDetails/{accountId}`            | Update bank account        |
| PUT    | `/bankDetails/{accountId}/primary`    | Set account as primary     |

### Payment Schedule

| Method | Endpoint                        | Description             |
|--------|---------------------------------|-------------------------|
| GET    | `/paymentSchedule/{loanId}`     | Fetch payment schedule  |

### Notifications

| Method | Endpoint                        | Description           |
|--------|---------------------------------|-----------------------|
| GET    | `/notification/{customerId}`    | Fetch notifications   |

### Queries

| Method | Endpoint                  | Description             |
|--------|---------------------------|-------------------------|
| GET    | `/queries/{customerId}`   | Fetch customer queries  |
| POST   | `/query`                  | Raise a new query       |

### Health Check

| Method | Endpoint | Description     |
|--------|----------|-----------------|
| GET    | `/test`  | Server check    |

---

## Getting Started

### Prerequisites

- Java 8 or higher
- Maven 3.x
- Microsoft SQL Server

### Setup

1. **Clone the repository**

   ```bash
   git clone https://github.com/<your-username>/LMS_CustomerPortalBackend.git
   cd LMS_CustomerPortalBackend
   ```

2. **Configure the database**

   Update `src/main/resources/application.properties` with your SQL Server connection details:

   ```properties
   spring.datasource.url=jdbc:sqlserver://<host>:1433;databaseName=LMS_DEMO;encrypt=true;trustServerCertificate=true
   spring.datasource.username=<your-username>
   spring.datasource.password=<your-password>
   ```

3. **Build the project**

   ```bash
   mvn clean install
   ```

4. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

5. **Access the API**

   ```
   http://localhost:8080/api/v1
   ```

---

## Architecture

The project follows a clean **layered architecture**:

- **Controller Layer** – Handles HTTP requests and routes them to the appropriate service
- **Service Layer** – Contains business logic
- **Repository Layer** – Interfaces with the database using Spring Data JPA
- **DTO Layer** – Defines data transfer objects for request/response payloads
- **Entity Layer** – Maps database tables to Java objects
- **Exception Layer** – Provides centralized exception handling with structured error responses

All API responses are wrapped in a standardized `ResponseData` object for consistent formatting across endpoints.
