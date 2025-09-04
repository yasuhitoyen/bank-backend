# Bank Backend (Spring Boot CRUD)

A simple **banking backend application** built with **Spring Boot** that demonstrates CRUD operations, transactional money transfers, and REST APIs.  
It manages **Accounts** and **Transactions** using a relational database and exposes endpoints for registering users, viewing accounts, and transferring money.

---

## Features

- **Account Management**
  - Create/register new accounts with initial balance
  - View all accounts with current balances
- **Transaction Processing**
  - Transfer money between accounts (transactionally safe)
- **Persistence Layer**
  - Spring Data JDBC `CrudRepository` for database operations
  - Custom queries for fetching and updating balances
- **Configuration**
  - Uses HikariCP connection pooling
  - Externalized DB configuration via `application.properties`

---

## Tech Stack

- **Java 17+**
- **Spring Boot**
- **Spring Data JDBC**
- **HikariCP**
- **Maven**

---

## API Endpoints

### Get All Accounts
```
GET /accounts
```
Returns a list of all accounts with balances.

---

### Register a New Account
```
POST /register
```
**Request Body (JSON):**
```json
{
  "name": "Alice",
  "amount": 1000.00
}
```

---

### Transfer Money
```
POST /transfer
```
**Request Body (JSON):**
```json
{
  "idSender": 1,
  "idReceiver": 2,
  "amount": 250.00
}
```

Performs a money transfer between accounts atomically.

---

## Project Structure

```
src/main/java/com/yasu/bank_crud
│
├── BankCrudApplication.java      # Main entry point
├── configs/
│   └── ProjectConfig.java        # Database configuration (HikariCP)
├── controllers/
│   └── TransactionController.java # REST endpoints
├── models/
│   ├── Account.java              # Account entity
│   └── Transaction.java          # Transaction entity
├── repositories/
│   └── TransactionRepository.java # DB operations
├── services/
│   └── TransactionService.java    # Business logic
└── mappers/
    └── AccountMapper.java        # RowMapper for JDBC
```

---

## Getting Started

### 1. Clone the repo
```bash
git clone https://github.com/yasuhitoyen/bank-backend.git
cd bank-backend
```

### 2. Configure the database
In `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bank_crud
spring.datasource.username=your_user
spring.datasource.password=your_password
```

### 3. Build & Run
```bash
mvn spring-boot:run
```

The app will be available at: [http://localhost:8080](http://localhost:8080)

---

## Future Improvements
- Add authentication & authorization (Spring Security)
- Improve error handling (e.g., insufficient funds, invalid IDs)
- Add integration tests
- Extend to support transaction history

---

## License
MIT License
