# Employee Management System

A RESTful backend application developed using **Java 17, Spring Boot, Spring Data JPA, Hibernate and PostgreSQL** to manage employee records through REST APIs.

The project demonstrates backend development concepts including layered architecture, DTO pattern, CRUD operations, input validation, database integration and centralized exception handling.

**Repository:** [Employee Management System – GitHub](https://github.com/karthikkolati/Employee-Management-System)

---

## Project Overview

The Employee Management System provides REST APIs to perform employee management operations. It follows a layered architecture to maintain separation of concerns and make the application easier to maintain and extend.

### Key Features

- Implemented complete Employee CRUD operations using REST APIs.
- Designed layered architecture using Controller, Service and Repository layers.
- Implemented DTO pattern using separate request and response DTOs.
- Integrated PostgreSQL using Spring Data JPA and Hibernate.
- Added input validation using Jakarta Bean Validation.
- Implemented centralized exception handling using `@ControllerAdvice`.
- Prevented duplicate employee email addresses.
- Implemented custom exceptions for duplicate emails and employee records not found.
- Returned appropriate HTTP status codes for successful operations and errors.

## Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java 17 |
| Backend Framework | Spring Boot |
| ORM Framework | Hibernate |
| Data Access | Spring Data JPA |
| Database | PostgreSQL |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven |
| API Testing | Postman |
| IDE | Eclipse |

## Application Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.

```text
                  Client / Postman
                         |
                         v
                EmployeeController
                         |
                         v
                  EmployeeService
                         |
                         v
                EmployeeRepository
                         |
                         v
                    PostgreSQL


             Supporting Components

             Employee Entity
             EmployeeRequestDTO
             EmployeeResponseDTO
             GlobalExceptionHandler
             Custom Exceptions
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Controller | Handles incoming HTTP requests and returns API responses. |
| Service | Implements employee-related business logic. |
| Repository | Performs database operations using Spring Data JPA. |
| Entity | Represents the employee database table. |
| DTO | Transfers data between the client and application. |
| Exception Handling | Handles application errors and returns appropriate HTTP responses. |

## REST API Documentation

**Base URL**

```text
http://localhost:8080/api/employees
```

### Available Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create a new employee |
| GET | `/api/employees` | Retrieve all employees |
| GET | `/api/employees/{id}` | Retrieve employee by ID |
| PUT | `/api/employees/{id}` | Update employee details |
| DELETE | `/api/employees/{id}` | Delete an employee |

### 1. Create Employee

**Method:** POST

**Endpoint:** `/api/employees`

Request Body:

```json
{
  "name": "Rahul Kumar",
  "email": "rahul@example.com",
  "department": "IT",
  "designation": "Java Developer",
  "salary": 45000
}
```

Successful Response: `201 Created`

```json
{
  "id": 1,
  "name": "Rahul Kumar",
  "email": "rahul@example.com",
  "department": "IT",
  "designation": "Java Developer",
  "salary": 45000.0
}
```

### 2. Get All Employees

**Method:** GET

**Endpoint:** `/api/employees`

Retrieves all employee records from the database.

### 3. Get Employee by ID

**Method:** GET

**Endpoint:** `/api/employees/1`

Retrieves the employee record associated with the specified ID.

### 4. Update Employee

**Method:** PUT

**Endpoint:** `/api/employees/1`

Request Body:

```json
{
  "name": "Rahul Kumar",
  "email": "rahul@example.com",
  "department": "IT",
  "designation": "Senior Java Developer",
  "salary": 60000
}
```

Updates the employee information and returns the updated employee details.

### 5. Delete Employee

**Method:** DELETE

**Endpoint:** `/api/employees/1`

Deletes the employee record associated with the specified ID.

Successful Response: `200 OK`

```text
Employee deleted successfully
```

## Validation and Exception Handling

The application uses Jakarta Bean Validation to validate incoming employee data and `@ControllerAdvice` for centralized exception handling.

### Validation Rules

| Field | Validation |
|---|---|
| Name | Cannot be empty |
| Email | Cannot be empty and must have a valid email format |
| Department | Cannot be empty |
| Designation | Cannot be empty |
| Salary | Required and must be greater than zero |

### Exception Handling

| Scenario | HTTP Status |
|---|---|
| Employee created successfully | 201 Created |
| Invalid or missing input fields | 400 Bad Request |
| Duplicate email address | 409 Conflict |
| Employee not found | 404 Not Found |
| Employee deleted successfully | 200 OK |

Example Validation Error:

```json
{
  "salary": "Salary must be greater than zero",
  "email": "Enter a valid email"
}
```

Example Duplicate Email Error:

```text
Email already exists!
```

## Database Configuration

The application uses PostgreSQL for persistent data storage.

Create the database:

```sql
CREATE DATABASE employee_management;
```

Configure the database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_management
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set the `DB_PASSWORD` environment variable to your PostgreSQL password before running the application.

**Note:** `ddl-auto=update` is configured for development. Production applications should use a controlled database migration strategy.

## Getting Started

Follow these steps to run the project locally.

### Prerequisites

Make sure the following tools are installed:

- Java 17 or later
- Maven
- PostgreSQL
- Git
- Postman (for API testing)

### Step 1: Clone the Repository

```bash
git clone https://github.com/karthikkolati/Employee-Management-System.git
```

### Step 2: Navigate to the Project Directory

```bash
cd Employee-Management-System
```

### Step 3: Create the PostgreSQL Database

```sql
CREATE DATABASE employee_management;
```

### Step 4: Configure Database Credentials

Set the `DB_PASSWORD` environment variable with your PostgreSQL password.

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

You can now test the REST APIs using Postman.

## API Testing

The application was manually tested using Postman.

The following scenarios were verified:

- Creating an employee with valid details.
- Retrieving all employees.
- Retrieving an employee using ID.
- Updating employee information.
- Deleting an employee.
- Preventing duplicate email addresses.
- Validating missing and invalid input fields.
- Rejecting zero and negative salary values.
- Handling requests for nonexistent employee IDs.

## Future Enhancements

The following features are planned for future development:

- Pagination and sorting.
- Swagger / OpenAPI documentation.
- Unit and integration testing using JUnit and Mockito.
- Docker containerization.
- Authentication and role-based authorization.

## Author

**Karthik Kolati**

Java Backend Developer | Computer Engineering Graduate

- **GitHub:** https://github.com/karthikkolati
- **LinkedIn:** https://www.linkedin.com/in/kolati-karthik-kumar-a98ba5337/

### Project Repository

[Employee Management System – View Source Code on GitHub](https://github.com/karthikkolati/Employee-Management-System)

---

If you find this project useful, feel free to explore the repository and share your feedback.