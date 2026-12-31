# Library Management System

[![Java CI - Library Management System](https://github.com/prachigavali06-boop/LibraryManagementSystem/actions/workflows/maven.yml/badge.svg)](https://github.com/prachigavali06-boop/LibraryManagementSystem/actions/workflows/maven.yml)

A Java-based Library Management System developed using Core Java, Maven, Spring Boot, Spring Security, JWT, Spring Data JPA, Hibernate, and MySQL.

This project demonstrates object-oriented programming, Java Generics, Collections Framework, REST API development, database integration, JWT authentication, role-based authorization, input validation, exception handling, logging, unit testing, and Continuous Integration (CI).

The application supports different types of library items, including Books and Magazines, using inheritance, abstraction, encapsulation, and polymorphism. It also demonstrates generic repository implementations using Map, Set, and sorted List collections.

The Spring Boot REST API uses Hibernate and MySQL for persistent data storage and Spring Security with JWT for securing API endpoints.

## Features

### Core Java Features

- Add and manage Books and Magazines.
- Display and search library items.
- Issue and return library items.
- Implement reusable generic repositories.
- Manage data using HashMap, HashSet, and ArrayList.
- Validate IDs, titles, authors, publishers, and magazine issue numbers.
- Prevent duplicate item IDs.
- Handle exceptions using custom exception classes.
- Record application events using SLF4J and Logback.

### Spring Boot REST API Features

- RESTful endpoints for managing library items.
- Add Books and Magazines through POST requests.
- Retrieve all library items.
- Search items by title.
- Retrieve items using unique IDs.
- Retrieve available library items.
- Issue and return items using PUT requests.
- Validate incoming requests.
- Centralized exception handling using `@RestControllerAdvice`.
- Structured JSON error responses.
- CORS configuration for frontend integration.

### JPA, Hibernate and MySQL Features

- MySQL database integration.
- Hibernate ORM for object-relational mapping.
- JPA entities for LibraryItem, Book, and Magazine.
- `SINGLE_TABLE` inheritance strategy.
- Spring Data JPA repository using `JpaRepository`.
- Custom JPQL queries.
- Persistent data storage across application restarts.
- Environment-variable-based database configuration.

### JWT Authentication and Spring Security

- User registration and login functionality.
- Secure password storage using BCrypt password encoding.
- JWT generation after successful login.
- JWT validation using a custom authentication filter.
- Stateless authentication using Spring Security.
- Role-based authorization with USER and ADMIN roles.
- Protected library API endpoints.
- Only ADMIN users can add Books and Magazines.
- USER and ADMIN users can access permitted library operations.
- Custom JSON responses for unauthorized and forbidden requests.

## OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Inheritance | `Book` and `Magazine` extend `LibraryItem`. |
| Encapsulation | Private fields with getters and setters. |
| Abstraction | `LibraryItem` is an abstract class and `Borrowable` defines an interface contract. |
| Polymorphism | `displayDetails()` has different implementations for Books and Magazines. |

## Technologies Used

- Java 17
- Spring Boot 4.2.1
- Spring Boot Web MVC
- Spring Security
- JWT (JJWT 0.12.6)
- Spring Data JPA
- Hibernate ORM
- MySQL 8
- Maven
- Java Collections Framework
- Java Generics
- JUnit 5
- Mockito
- Spring MockMvc
- BCrypt Password Encoder
- SLF4J and Logback
- Git and GitHub
- GitHub Actions
- IntelliJ IDEA

## Project Structure

```text
LibraryManagementSystem/
│
├── .github/
│   └── workflows/
│       └── maven.yml
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/prachi/librarymanagementsystem/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── interfaces/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── security/
│   │   │       ├── service/
│   │   │       ├── exception/
│   │   │       └── LibraryManagementApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/prachi/librarymanagementsystem/
│
├── DESIGN_NOTES.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/prachigavali06-boop/LibraryManagementSystem.git
cd LibraryManagementSystem
```

### 2. Open the Project

Open the cloned project in IntelliJ IDEA and allow Maven to download the dependencies.

### 3. Configure MySQL

Make sure MySQL Server is installed and running.

Create the database:

```sql
CREATE DATABASE library_management;
```

### 4. Configure Environment Variables

Configure the following environment variables in your IntelliJ IDEA Run Configuration:

```text
DB_URL=jdbc:mysql://localhost:3306/library_management
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_base64_encoded_secret
```

`JWT_SECRET` is used to sign and validate JWT tokens. Use a secure Base64-encoded secret containing at least 256 bits of random data.

Do not commit actual database passwords or JWT secrets to GitHub.

### 5. Run the Spring Boot Application

Run `LibraryManagementApplication.java` from IntelliJ IDEA.

Application URL:

```text
http://localhost:8080
```

Hibernate automatically creates or updates the database tables according to the configured JPA settings.

### 6. Run Automated Tests

On Windows PowerShell:

```powershell
.\mvnw.cmd clean test
```

On Linux/macOS:

```bash
./mvnw clean test
```

## REST API Documentation

**Base URL:**

```text
http://localhost:8080
```

### Authentication Endpoints

Authentication endpoints are publicly accessible so users can register and log in.

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate a user and receive a JWT |

### Register a User

```http
POST /api/auth/register
```

Example JSON:

```json
{
    "username": "prachi",
    "password": "your_password"
}
```

A successful registration creates a USER account and returns an authentication token.

### Login

```http
POST /api/auth/login
```

Example JSON:

```json
{
    "username": "prachi",
    "password": "your_password"
}
```

After successful authentication, the API returns an authentication response containing:

- JWT token
- Username
- User role

### Using the JWT Token

For protected endpoints, include the token in the HTTP Authorization header.

```http
Authorization: Bearer <your_jwt_token>
```

The JWT authentication filter validates the token and establishes the user's authentication context before the request reaches the controller.

### Library API Endpoints

**Base URL:**

```text
http://localhost:8080/api/library
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/library` | Display API welcome message |
| GET | `/api/library/items` | Retrieve all library items |
| GET | `/api/library/items/{id}` | Retrieve item by ID |
| GET | `/api/library/search?title=java` | Search items by title |
| GET | `/api/library/available` | Retrieve available items |
| POST | `/api/library/books` | Add a book |
| POST | `/api/library/magazines` | Add a magazine |
| PUT | `/api/library/items/{id}/issue` | Issue an item |
| PUT | `/api/library/items/{id}/return` | Return an item |

All library endpoints require authentication.

### Role-Based Access Control

| Operation | USER | ADMIN |
|---|---|---|
| View library items | Allowed | Allowed |
| Search library items | Allowed | Allowed |
| View available items | Allowed | Allowed |
| Issue an item | Allowed | Allowed |
| Return an item | Allowed | Allowed |
| Add a book | Not allowed | Allowed |
| Add a magazine | Not allowed | Allowed |

Newly registered users receive the USER role automatically. Users cannot select the ADMIN role during registration.

### Add a Book

```http
POST /api/library/books
```

Example JSON:

```json
{
    "itemId": 301,
    "title": "Spring Security Guide",
    "author": "Prachi",
    "available": true
}
```

Requires ADMIN authorization.

### Add a Magazine

```http
POST /api/library/magazines
```

Example JSON:

```json
{
    "itemId": 201,
    "title": "Science Today",
    "publisher": "ABC Publications",
    "issueNumber": 12,
    "available": true
}
```

Requires ADMIN authorization.

### Retrieve All Items

```http
GET /api/library/items
```

### Search Items by Title

```http
GET /api/library/search?title=java
```

Uses a custom JPQL query to search titles.

### Retrieve an Item by ID

```http
GET /api/library/items/101
```

### Retrieve Available Items

```http
GET /api/library/available
```

Returns library items whose availability status is true.

### Issue an Item

```http
PUT /api/library/items/101/issue
```

Changes the item's availability status to false.

### Return an Item

```http
PUT /api/library/items/101/return
```

Changes the item's availability status to true.

## Database Design

### Entity Structure

| Entity | Fields |
|---|---|
| LibraryItem | itemId, title, available |
| Book | author |
| Magazine | publisher, issueNumber |
| User | username, password, role |

`LibraryItem` is the abstract parent entity of `Book` and `Magazine`.

`User` stores registered user credentials and roles. Passwords are stored as BCrypt hashes rather than plain text.

### Inheritance Strategy

Hibernate uses the `SINGLE_TABLE` inheritance strategy.

- A single database table stores Books and Magazines.
- The `item_type` discriminator column identifies the entity type.
- `BOOK` identifies Book records.
- `MAGAZINE` identifies Magazine records.

### Repository Design

`LibraryItemRepository` extends:

```java
JpaRepository<LibraryItem, Integer>
```

It provides database operations such as:

- `save()`
- `findAll()`
- `findById()`
- `existsById()`
- `deleteById()`

`UserRepository` manages user records and provides username-based lookup functionality.

### Custom JPQL Queries

**Search by title:**

```java
@Query("SELECT i FROM LibraryItem i WHERE LOWER(i.title) LIKE LOWER(CONCAT('%', :title, '%'))")
List<LibraryItem> searchByTitle(@Param("title") String title);
```

**Find available items:**

```java
@Query("SELECT i FROM LibraryItem i WHERE i.available = true")
List<LibraryItem> findAvailableItems();
```

## JWT Authentication Architecture

The application uses Spring Security and JSON Web Tokens to secure REST API requests.

### Authentication Flow

1. A user registers using the registration endpoint.
2. The application encodes the password using BCrypt before storing it.
3. The user logs in using their username and password.
4. Spring Security authenticates the credentials.
5. The application generates a JWT token after successful authentication.
6. The client sends the token in the Authorization header for protected requests.
7. `JwtAuthenticationFilter` extracts and validates the token.
8. User details are loaded from the database.
9. Spring Security establishes the authentication context.
10. Role-based authorization determines whether the user can access the requested operation.

### Security Components

| Component | Responsibility |
|---|---|
| `SecurityConfig` | Configures security rules, authentication, and authorization |
| `JwtService` | Generates and validates JWT tokens |
| `JwtAuthenticationFilter` | Processes JWT tokens in incoming requests |
| `CustomUserDetailsService` | Loads user details from the database |
| `PasswordConfig` | Provides BCrypt password encoding |
| `AuthService` | Handles registration and login |
| `AuthController` | Exposes authentication endpoints |
| `CustomAuthenticationEntryPoint` | Handles unauthorized requests |
| `CustomAccessDeniedHandler` | Handles forbidden requests |

### Security Response Codes

| Status Code | Meaning |
|---|---|
| 401 Unauthorized | Missing or invalid authentication |
| 403 Forbidden | Authenticated user does not have the required role |

## Request Validation and Error Handling

The application validates incoming data before saving library items.

### Validation Rules

- Item ID must be greater than zero.
- Item title cannot be empty.
- Book author cannot be empty.
- Magazine publisher cannot be empty.
- Magazine issue number must be greater than zero.
- Duplicate item IDs are rejected.
- Missing library items are handled using custom exceptions.

### HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request processed successfully |
| 201 Created | Library item created successfully |
| 400 Bad Request | Invalid input or duplicate item ID |
| 401 Unauthorized | Authentication is required or invalid |
| 403 Forbidden | Insufficient permissions |
| 404 Not Found | Requested item does not exist |
| 500 Internal Server Error | Unexpected server-side error |

### Global Exception Handling

The application uses `GlobalExceptionHandler` with `@RestControllerAdvice` to handle exceptions centrally.

`ErrorResponse` provides structured JSON error responses.

SLF4J with Logback is used for logging warnings and unexpected application errors. Internal exception details are not exposed in API responses.

## CORS Configuration

The REST controller uses `@CrossOrigin` to allow requests from the frontend development server.

Configured origin:

```text
http://localhost:5173
```

## Collections Framework and Generic Repositories

The project demonstrates reusable generic repository implementations using Java Generics and the Collections Framework.

### GenericRepository

- Defines common CRUD operations.
- Supports different data types and identifier types through generics.

### MapRepository

- Uses `HashMap<ID, T>`.
- Uses unique IDs as keys for efficient lookup.

### SetRepository

- Uses `HashSet<T>`.
- Maintains unique objects and supports ID-based searching.

### SortedListRepository

- Uses `ArrayList<T>` with a `Comparator<T>`.
- Maintains records in sorted order.

These implementations demonstrate collection-based repository design alongside the database-backed Spring Data JPA repository.

## Testing

The project uses JUnit 5, Mockito, and Spring MockMvc for automated testing.

The latest complete local test run completed successfully with **55 tests, 0 failures, and 0 errors**.

### Service-Layer Unit Testing

The service layer includes tests covering:

- Adding Books and Magazines.
- Preventing duplicate item IDs.
- Searching for library items.
- Handling missing items.
- Issuing and returning library items.
- Validating invalid IDs.
- Rejecting null and blank inputs.
- Validating magazine publisher and issue number.
- Retrieving all items.
- Retrieving available items.
- Searching items by title.
- Verifying repository interactions using Mockito.

### Authentication Service Testing

Authentication service tests cover:

- Successful user registration.
- Rejecting duplicate usernames.
- Successful login.
- Rejecting invalid login credentials.

### Mockito

Mockito is used to mock repository dependencies so service-layer tests can verify business logic without requiring actual database operations.

Important Mockito methods used include:

- `mock()`
- `when()`
- `thenReturn()`
- `verify()`
- `never()`
- `verifyNoInteractions()`

### Controller and Repository Testing

Additional tests cover REST controller behavior and the generic Map, Set, and SortedList repository implementations.

### Run Tests

Windows:

```powershell
.\mvnw.cmd clean test
```

Linux/macOS:

```bash
./mvnw clean test
```

## Continuous Integration with GitHub Actions

The project uses GitHub Actions to automatically build and test the application.

Workflow file:

```text
.github/workflows/maven.yml
```

### CI Workflow

The workflow is triggered automatically on:

- Pushes to the `main` branch.
- Pull requests targeting the `main` branch.

### Automated Steps

1. Check out the repository.
2. Set up Java 17.
3. Configure Maven dependency caching.
4. Execute Maven tests using:

```bash
./mvnw -B clean test
```

If any test fails, the workflow reports a failed CI run.

**CI Status:** [View GitHub Actions Workflow](https://github.com/prachigavali06-boop/LibraryManagementSystem/actions)

## Design Notes

- The project follows a layered architecture consisting of Controller, Service, Repository, Model, DTO, Security, Config, and Exception layers.
- `LibraryItem` acts as the abstract parent entity.
- `Book` and `Magazine` inherit common properties.
- `Borrowable` defines the contract for issuing and returning items.
- `LibraryService` manages business logic and validation.
- `LibraryItemRepository` handles database operations using Spring Data JPA.
- Hibernate manages entity persistence and object-relational mapping.
- JPQL is used for custom database queries.
- `GlobalExceptionHandler` centralizes REST API error handling.
- Spring Security handles authentication and role-based authorization.
- JWT provides stateless authentication for protected API endpoints.
- BCrypt is used for password hashing.
- Mockito supports isolated service-layer unit testing.
- GitHub Actions automates testing during code integration.
- Database credentials and JWT secrets are provided through environment variables.

For additional design details, see `DESIGN_NOTES.md`.

## Learning Outcomes

Through this project, I gained practical experience with:

- Java OOP concepts.
- Abstract classes and interfaces.
- Java Generics and Collections Framework.
- HashMap, HashSet, and ArrayList.
- Functional interfaces and Comparator.
- Input validation and exception handling.
- Logging using SLF4J and Logback.
- Unit testing using JUnit 5 and Mockito.
- REST API development using Spring Boot.
- Spring Data JPA and Hibernate.
- Entity mapping and inheritance strategies.
- MySQL database integration.
- Custom JPQL queries.
- Spring Security.
- JWT-based authentication.
- Role-based authorization.
- BCrypt password encoding.
- Maven project management.
- Git and GitHub version control.
- Continuous Integration using GitHub Actions.

## Author

**Prachi Sunil Gavali**


B.Tech – Information Technology
