# Employee Management System

Employee Management REST API built using Spring Boot and H2 Database.

Supports:

* Employee CRUD
* Address Management
* Validation
* Pagination
* Exception Handling

---

# Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* H2 Database
* Lombok
* Maven

---

# Project Setup

## Prerequisites

Install:

* Java 21+
* Maven 3.9+
* Spring boot 4.0
* IntelliJ / VS Code

---

# How To Start Application
```

Move into project folder:

```bash
cd employeemanagmentsystem
```

Start application:

```bash
mvn spring-boot:run
```

OR

```bash
./mvnw spring-boot:run
```

Application will start at:

```text
http://localhost:8080
```

---

# Database Configuration

Project uses H2 file database.

Configuration:

```yaml
spring:
  datasource:
    url: jdbc:h2:file:./data/employeedb
    driver-class-name: org.h2.Driver
    username: sa
    password:

  jpa:
    database-platform: org.hibernate.dialect.H2Dialect

    hibernate:
      ddl-auto: update

  h2:
    console:
      enabled: true
```

---

# Connect H2 Console

Open browser:

```text
http://localhost:8080/h2-console
```

Use below values:

| Property | Value                          |
| -------- | ------------------------------ |
| JDBC URL | jdbc:h2:file:./data/employeedb |
| Username | sa                             |
| Password | leave empty                    |

Click:

```text
Connect
```

---

# API Base URL

```text
http://localhost:8080
```

---

# APIs

## 1. Create Employee

```http
POST /api/v1/employees
```

Sample Request:

```json
{
  "firstName": "Sushil",
  "lastName": "Kumar",
  "email": "sushil@gmail.com",
  "phoneNumber": "9876501111",
  "userName": "sushil123",
  "password": "Test@1234",
  "designation": "QA_ENGINEER",
  "employmentType": "CONTRACT",
  "addresses": [
    {
      "addressLine1": "Ekta Apartment",
      "addressLine2": "Block B1",
      "city": "Delhi",
      "state": "Delhi",
      "country": "India",
      "postalCode": "110042"
    }
  ]
}
```

---

## 2. Get Employee By ID

```http
GET /
```

Example:

```text
http://localhost:8080/
```

---

## 3. Update Employee

```http
PUT /api/v1/employees/{id}
```

Example:

```text
PUT /api/v1/employees/3
```

Sample Body:

```json
{
  "firstName": "Amit",
  "lastName": "Choudhary",
  "email": "amit@gmail.com",
  "phoneNumber": "9876543211",
  "userName": "amit1",
  "password": "pass123",
  "designation": "QA_ENGINEER",
  "employmentType": "CONTRACT"
}
```

---

## 4. Delete Employee

```http
DELETE /api/v1/employees/{id}
```

Example:

```text
DELETE /api/v1/employees/3
```

---

## 5. Pagination Example

```http
GET /api/v1/employees?page=0&size=10
```

Example:

```text
http://localhost:8080/api/v1/employees?page=0&size=10
```

---

# Validation

Request validation supported using:

* @NotBlank
* @Email
* @Pattern
* @Size
* @Valid

---

# Features

✔ Employee CRUD
✔ Address CRUD
✔ DTO Mapping
✔ Validation
✔ Exception Handling
✔ Pagination
✔ H2 Console Support

---

# Author

Gaurav
