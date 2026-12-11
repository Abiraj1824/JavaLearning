# Employee Management REST API

A RESTful Employee Management application built using **Java 21, Spring Boot, Spring Data JPA, and MySQL**.

## Project Overview

This project provides REST API endpoints to manage employee records. It supports creating, retrieving, updating, and deleting employee information.

## Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- MySQL 8.4
- Maven
- Jakarta Bean Validation
- Postman

## Project Structure

```text
EmployeeManagementAPI/
├── src/
│   ├── main/
│   │   ├── java/com/employee/management/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── EmployeeManagementApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Features

- Create a new employee
- Retrieve all employees
- Retrieve an employee by ID
- Update employee details
- Delete an employee
- Validate employee input
- Handle employee-not-found exceptions
- Store employee records in MySQL

## API Endpoints

Base URL: `http://localhost:8080/api/employees`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Sample JSON

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "department": "IT",
  "salary": 50000
}
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE employee_db;
```

Configure your MySQL username and password in `src/main/resources/application.properties`.

Do not commit database passwords or other credentials to GitHub.

## Run the Application

1. Clone the repository.
2. Open the `EmployeeManagementAPI` folder in IntelliJ IDEA.
3. Configure MySQL credentials.
4. Load Maven dependencies.
5. Run `EmployeeManagementApiApplication.java`.

The application will start at:

`http://localhost:8080`

## Testing

API endpoints were tested using Postman, including CRUD operations and invalid input validation.

## Author

**Abiraj**

