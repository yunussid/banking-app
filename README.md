# Banking Application - Spring Boot REST API

A complete Spring Boot RESTful banking application with comprehensive account management, transaction processing, and transaction history tracking.

## Features

✅ **Account Management**
- Create accounts with various types (SAVINGS, CHECKING, BUSINESS)
- Update account information
- Delete accounts
- Retrieve account by ID or account number
- Get all accounts or by holder name

✅ **Financial Operations**
- Deposit money to accounts
- Withdraw money with balance validation
- Transfer funds between accounts with validation
- Automatic balance calculations

✅ **Transaction History**
- Comprehensive transaction logging for all operations
- Track deposits, withdrawals, and transfers
- Transaction history retrieval ordered by latest first
- Reference IDs for linking transfer transactions

✅ **Exception Handling**
- Global centralized exception handling
- Custom AccountException for business errors
- Standardized error responses with ErrorDetails
- Clear error codes for all error scenarios

✅ **Data Persistence**
- MySQL database integration with Hibernate ORM
- JPA entities with audit timestamps
- Automatic schema generation

## Technologies Used

- **Spring Boot**: 4.0.1
- **Java**: 22
- **Spring Data JPA**: ORM framework
- **Hibernate**: 7.2.0
- **MySQL**: 8.0+
- **Lombok**: 1.18.34 (Annotation processing)
- **Validation**: Jakarta validation annotations
- **Maven**: Build tool

## Project Structure

```
banking-app/
├── src/
│   ├── main/
│   │   ├── java/com/banking/app/
│   │   │   ├── controller/           # REST API endpoints
│   │   │   ├── service/              # Business logic
│   │   │   │   ├── AccountService.java
│   │   │   │   └── impl/
│   │   │   ├── repository/           # Data access layer
│   │   │   ├── entity/               # JPA entities
│   │   │   ├── dto/                  # Data Transfer Objects
│   │   │   ├── mapper/               # Entity-to-DTO mappers
│   │   │   └── exception/            # Exception handling
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/...
├── pom.xml
├── .gitignore
└── README.md
```

## API Endpoints

### Account Management
- `POST /api/accounts/create` - Create new account
- `GET /api/accounts` - Get all accounts
- `GET /api/accounts/{id}` - Get account by ID
- `GET /api/accounts/by-number/{accountNumber}` - Get account by number
- `GET /api/accounts/by-holder/{accountHolderName}` - Get accounts by holder name
- `PUT /api/accounts/{id}` - Update account
- `DELETE /api/accounts/{id}` - Delete account

### Financial Operations
- `POST /api/accounts/{id}/deposit` - Deposit money
- `POST /api/accounts/{id}/withdraw` - Withdraw money
- `POST /api/accounts/transfer` - Transfer funds between accounts

### Transaction History
- `GET /api/accounts/{id}/transactions` - Get transaction history for account

## Prerequisites

- Java 22 or higher
- Maven 3.9.x
- MySQL 8.0+

## Setup Instructions

### 1. Create Database
```sql
CREATE DATABASE banking_db;
```

### 2. Configure Database Connection
Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build Project
```bash
mvn -DskipTests clean package
```

### 4. Run Application
```bash
java -jar target/banking-app-0.0.1-SNAPSHOT.jar
```

Application runs on: **http://localhost:8085/api**

## Example API Usage

### Create Account
```bash
POST http://localhost:8085/api/accounts/create
Content-Type: application/json

{
  "accountNumber": "ACC001",
  "accountHolderName": "John Doe",
  "accountType": "SAVINGS",
  "balance": 50000.00,
  "email": "john@example.com",
  "phoneNumber": "9876543210"
}
```

### Deposit Money
```bash
POST http://localhost:8085/api/accounts/1/deposit
Content-Type: application/json

{
  "amount": 5000.00
}
```

### Withdraw Money
```bash
POST http://localhost:8085/api/accounts/1/withdraw
Content-Type: application/json

{
  "amount": 2000.00
}
```

### Transfer Funds
```bash
POST http://localhost:8085/api/accounts/transfer
Content-Type: application/json

{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 10000.00,
  "description": "Payment for services"
}
```

### Get Transaction History
```bash
GET http://localhost:8085/api/accounts/1/transactions
```

## Error Handling

All errors are handled globally and return standardized `ErrorDetails` response:

```json
{
  "timestamp": "2026-02-01T13:02:00",
  "message": "Insufficient balance. Current balance: 5000.00",
  "details": "uri=/api/accounts/1/withdraw",
  "errorCode": "INSUFFICIENT_BALANCE"
}
```

### Common Error Codes
- `ACCOUNT_NOT_FOUND` - Account does not exist
- `INVALID_AMOUNT` - Invalid transaction amount
- `INSUFFICIENT_BALANCE` - Not enough balance for withdrawal/transfer
- `INVALID_TRANSFER` - Cannot transfer to same account
- `SOURCE_ACCOUNT_NOT_FOUND` - Source account for transfer not found
- `DESTINATION_ACCOUNT_NOT_FOUND` - Destination account for transfer not found

## Transaction Types

- `DEPOSIT` - Money deposited to account
- `WITHDRAWAL` - Money withdrawn from account
- `TRANSFER_OUT` - Money sent to another account
- `TRANSFER_IN` - Money received from another account

## Key Design Patterns Used

✅ **DTO Pattern** - Separation of API contracts from entities
✅ **Repository Pattern** - Data access abstraction
✅ **Service Layer Pattern** - Business logic separation
✅ **Global Exception Handling** - Centralized error handling
✅ **Record Classes** - Immutable data structures for DTOs
✅ **Mapper Pattern** - Entity-to-DTO conversions
✅ **Dependency Injection** - Spring's @RequiredArgsConstructor

## Validation Rules

- Account number must not be blank
- Account holder name must not be blank
- Email must be valid format
- Phone number must be 10 digits
- Balance must be greater than 0
- Transaction amounts must be greater than 0
- Cannot transfer to same account

## Configuration

**Port**: 8085
**Context Path**: /api
**Database**: MySQL
**Auto DDL**: Update (creates/updates tables automatically)

## Future Enhancements

- Add Swagger/OpenAPI documentation
- Implement Spring Security for authentication/authorization
- Add transaction pagination and filtering
- Implement transaction search by date range
- Add scheduled jobs for account maintenance
- Implement file export functionality (CSV, PDF)
- Add transaction notifications/alerts

## Author

Yunus Iqbal Siddique

## License

Open source - Use freely for learning and development

