# 🏦 Banking REST API

A simple Banking Management REST API built using **Spring Boot**, **Spring Data JPA**, and **MySQL** following the **Layered Architecture**.

This project demonstrates the implementation of CRUD operations along with banking transactions such as Deposit and Withdraw using RESTful APIs.

---

## 🚀 Features

- Create a Bank Account
- Retrieve Account by ID
- Retrieve All Accounts
- Deposit Money
- Withdraw Money
- RESTful API Design
- Layered Architecture
- DTO Pattern
- Entity Mapping
- Spring Data JPA Integration
- MySQL Database

---

## 🛠 Tech Stack

| Technology | Version |
|------------|----------|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Web MVC | Latest |
| Spring Data JPA | Latest |
| MySQL | 8+ |
| Maven | Latest |
| Lombok | Latest |

---

## 📁 Project Structure

```
src
│
├── controller
│     └── AccountController
│
├── dto
│     └── AccountDto
│
├── entity
│     └── Account
│
├── mapper
│     └── AccountMapper
│
├── repository
│     └── AccountRepository
│
├── service
│     ├── AccountService
│     └── impl
│           └── AccountServiceImpl
│
└── resources
      └── application.properties
```

---

## 🏗 Architecture

```
                Client
                  │
                  ▼
          REST Controller
                  │
                  ▼
            Service Layer
                  │
                  ▼
         Repository Layer
                  │
                  ▼
             MySQL Database
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 21
- Maven
- MySQL Server
- IntelliJ IDEA / Eclipse

---

### Clone Repository

```bash
git clone https://github.com/<your-username>/bank.git
```

```bash
cd bank
```

---

### Configure Database

Update your `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bank_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### Run Application

Using Maven

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

---

Application will start at

```
http://localhost:8080
```

---

# 📌 API Endpoints

## Create Account

**POST**

```
/api/accounts
```

Request

```json
{
    "accountHolderName":"John",
    "balance":1000
}
```

Response

```json
{
    "id":1,
    "accountHolderName":"John",
    "balance":1000
}
```

---

## Get Account

**GET**

```
/api/accounts/{id}
```

Example

```
GET /api/accounts/1
```

---

## Deposit Money

**PUT**

```
/api/accounts/{id}/deposit
```

Request

```json
{
    "amount":500
}
```

---

## Withdraw Money

**PUT**

```
/api/accounts/{id}/withdraw
```

Request

```json
{
    "amount":200
}
```

---

## Get All Accounts

**GET**

```
/api/accounts
```

---

# 🗄 Database

Example Table

| Column | Type |
|---------|------|
| id | BIGINT |
| account_holder_name | VARCHAR |
| balance | DOUBLE |

---

# 🧪 Testing

You can test the APIs using

- Postman
- Thunder Client
- Insomnia
- cURL

---

# 📚 Concepts Used

- Spring Boot
- REST APIs
- Dependency Injection
- Constructor Injection
- DTO Pattern
- Entity Mapping
- Spring Data JPA
- Repository Pattern
- Layered Architecture
- Exception Handling
- HTTP Status Codes

---

# 🔮 Future Enhancements

- JWT Authentication
- Spring Security
- Global Exception Handling
- Validation using Bean Validation
- Swagger/OpenAPI Documentation
- Transaction History
- Money Transfer Between Accounts
- Account Deletion
- Pagination & Sorting
- Docker Support
- Unit Testing with JUnit & Mockito
- Integration Testing
- Logging using Logback
- CI/CD Pipeline
- AWS Deployment

---

# 👨‍💻 Author

**Dipak Mali**

Java Backend Developer

- Java
- Spring Boot
- REST APIs
- MySQL
- Microservices
- AWS (Learning)

---

## ⭐ Support

If you found this project helpful, consider giving it a ⭐ on GitHub.
