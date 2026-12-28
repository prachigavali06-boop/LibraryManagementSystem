# LibraryManagementSystem

A Java-based Library Management System developed using Core Java, Maven, Spring Boot, Spring Data JPA, Hibernate, and MySQL.

This project demonstrates object-oriented programming, generic repositories, Java Collections Framework, REST API development, database integration, request validation, exception handling, logging, and automated testing.

The application supports different types of library items, including Books and Magazines, using inheritance, abstraction, encapsulation, and polymorphism. It also implements generic repositories using Map, Set, and sorted List collections.

The Spring Boot REST API uses Hibernate and MySQL for persistent storage, allowing library items to remain saved even after application restarts.

## Features

### Core Java Features

- **Add Library Items:** Add books and magazines with unique IDs and required details.
- **Display Library Items:** View library items with their availability status.
- **Search Items:** Search library items using their unique ID.
- **Issue Items:** Issue available books and magazines.
- **Return Items:** Return previously issued library items.
- **Generic Repository:** Implement reusable CRUD operations using Java Generics.
- **Multiple Collection Implementations:** Manage data using HashMap, HashSet, and sorted ArrayList.
- **Input Validation:** Validate item IDs, titles, authors, publishers, magazine issue numbers, and duplicate entries.
- **Exception Handling:** Handle missing library items using custom exception handling.
- **Logging:** Record application events, warnings, and errors using SLF4J and Logback.
- **Unit Testing:** Verify application functionality and edge cases using JUnit 5.

### Spring Boot REST API Features

- RESTful endpoints for managing library items.
- Add Books and Magazines through POST requests.
- Retrieve all library items.
- Search library items using title query parameters.
- Retrieve items using their unique IDs.
- Retrieve only available library items.
- Issue and return library items using PUT requests.
- Request validation and duplicate ID checking.
- Centralized exception handling using `@RestControllerAdvice`.
- Structured JSON error responses.
- CORS configuration for frontend integration.

### JPA, Hibernate and MySQL Features

- MySQL database integration for permanent data storage.
- Hibernate ORM for object-relational mapping.
- JPA entities for LibraryItem, Book, and Magazine.
- `SINGLE_TABLE` inheritance strategy for Book and Magazine.
- Spring Data JPA repository using `JpaRepository`.
- Custom JPQL queries for searching items by title.
- Custom JPQL query for retrieving available items.
- Automatic table creation and updates using Hibernate.
- Environment-variable-based database configuration.
- Persistent storage across application restarts.

## OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Inheritance | `Book` and `Magazine` extend `LibraryItem`. |
| Encapsulation | Private fields with getters and setters. |
| Abstraction | `LibraryItem` is an abstract class and `Borrowable` defines an interface contract. |
| Polymorphism | `displayDetails()` has different implementations for books and magazines. |

## Technologies Used

- Java (JDK 17+)
- Spring Boot 4.2.1
- Spring Boot Web MVC
- Spring Boot Data JPA
- Hibernate ORM
- MySQL 8
- Maven
- Java Collections Framework
- Java Generics
- JUnit 5
- Mockito
- Spring MockMvc
- SLF4J
- Logback
- IntelliJ IDEA
- Git and GitHub

## Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/prachi/librarymanagementsystem/
│   │   │       ├── LibraryManagementApplication.java
│   │   │       ├── Main.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── LibraryController.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   └── BookRequest.java
│   │   │       │
│   │   │       ├── interfaces/
│   │   │       │   └── Borrowable.java
│   │   │       │
│   │   │       ├── model/
│   │   │       │   ├── LibraryItem.java
│   │   │       │   ├── Book.java
│   │   │       │   └── Magazine.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── LibraryService.java
│   │   │       │
│   │   │       ├── exception/
│   │   │       │   ├── BookNotFoundException.java
│   │   │       │   ├── ErrorResponse.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       └── repository/
│   │   │           ├── LibraryItemRepository.java
│   │   │           ├── GenericRepository.java
│   │   │           ├── MapRepository.java
│   │   │           ├── SetRepository.java
│   │   │           └── SortedListRepository.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/prachi/librarymanagementsystem/
│
├── DESIGN_NOTES.md
├── pom.xml
└── README.md
```

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/prachigavali06-boop/LibraryManagementSystem.git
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

Set the following environment variables in your IntelliJ IDEA Run Configuration:

```text
DB_URL=jdbc:mysql://localhost:3306/library_management
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

Do not commit your actual database password to GitHub.

### 5. Run the Spring Boot Application

Run `LibraryManagementApplication.java` from IntelliJ IDEA.

The application starts at:

```text
http://localhost:8080
```

Hibernate automatically creates or updates the database table using the configured JPA settings.

### 6. Run the Original Core Java Application

Run `Main.java` to execute the console-based application, if required.

### 7. Run Tests

Execute:

```bash
mvn test
```

## REST API Documentation

**Base URL:**

```text
http://localhost:8080/api/library
```

### Available Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/library/library` | Display API welcome message |
| GET | `/api/library/items` | Retrieve all library items |
| GET | `/api/library/items/{id}` | Retrieve item by ID |
| GET | `/api/library/search?title=java` | Search items by title |
| GET | `/api/library/available` | Retrieve available items |
| POST | `/api/library/books` | Add a book |
| POST | `/api/library/magazines` | Add a magazine |
| PUT | `/api/library/items/{id}/issue` | Issue an item |
| PUT | `/api/library/items/{id}/return` | Return an item |

### 1. Add a Book

**Request:**

```http
POST http://localhost:8080/api/library/books
```

**JSON Body:**

```json
{
    "itemId": 101,
    "title": "Java Basics",
    "author": "James Gosling",
    "available": true
}
```

### 2. Add a Magazine

**Request:**

```http
POST http://localhost:8080/api/library/magazines
```

**JSON Body:**

```json
{
    "itemId": 201,
    "title": "Science Today",
    "publisher": "ABC Publications",
    "issueNumber": 12,
    "available": true
}
```

### 3. Retrieve All Library Items

```http
GET http://localhost:8080/api/library/items
```

Returns all books and magazines stored in the database.

### 4. Search Library Items by Title

```http
GET http://localhost:8080/api/library/search?title=java
```

Searches for items whose titles contain the provided search text.

This operation uses a custom JPQL query in `LibraryItemRepository`.

### 5. Retrieve an Item by ID

```http
GET http://localhost:8080/api/library/items/101
```

Retrieves the library item using its unique ID.

### 6. Retrieve Available Items

```http
GET http://localhost:8080/api/library/available
```

Returns all library items whose availability status is true.

This operation uses a custom JPQL query.

### 7. Issue an Item

```http
PUT http://localhost:8080/api/library/items/101/issue
```

Changes the item's availability status to false.

### 8. Return an Item

```http
PUT http://localhost:8080/api/library/items/101/return
```

Changes the item's availability status to true.

## Database Design

### Entity Structure

The application uses an abstract `LibraryItem` entity as the parent of `Book` and `Magazine`.

| Entity | Fields |
|---|---|
| LibraryItem | itemId, title, available |
| Book | author |
| Magazine | publisher, issueNumber |

### Inheritance Strategy

Hibernate uses the `SINGLE_TABLE` inheritance strategy.

- A single database table stores both Books and Magazines.
- The `item_type` discriminator column identifies the entity type.
- `BOOK` identifies Book records.
- `MAGAZINE` identifies Magazine records.

### Repository Design

`LibraryItemRepository` extends:

```java
JpaRepository<LibraryItem, Integer>
```

It provides built-in database operations such as:

- `save()`
- `findAll()`
- `findById()`
- `existsById()`
- `deleteById()`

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
| 404 Not Found | Requested library item does not exist |
| 500 Internal Server Error | Unexpected server-side error |

### Global Exception Handling

The application uses `GlobalExceptionHandler` with `@RestControllerAdvice` to handle exceptions centrally.

`ErrorResponse` provides structured JSON error responses.

The following HTTP errors are handled:

- **400 Bad Request:** Invalid or missing request input and validation errors.
- **404 Not Found:** Requested library item does not exist.
- **500 Internal Server Error:** Unexpected application errors.

SLF4J with Logback is used for logging:
- Warning logs record invalid requests and expected exceptions.
- Error logs capture unexpected application exceptions and stack traces.
- Internal exception details are not exposed in API responses.

## CORS Configuration

The REST controller uses `@CrossOrigin` to allow requests from the frontend development server.

Configured origin:

```text
http://localhost:5173
```

This allows a frontend application running on the configured origin to communicate with the backend REST API.

## Collections Framework and Generic Repositories

The project also demonstrates reusable generic repository implementations using Java Generics and the Collections Framework.

### 1. GenericRepository

- Defines common CRUD operations.
- Supports different data types and identifier types through generics.

### 2. MapRepository

- Uses `HashMap<ID, T>`.
- Uses unique IDs as keys for efficient lookup.

### 3. SetRepository

- Uses `HashSet<T>` to maintain unique objects.
- Implements ID-based searching and duplicate checking.

### 4. SortedListRepository

- Uses `ArrayList<T>` with a `Comparator<T>`.
- Maintains records in sorted order.

These implementations demonstrate collection-based repository design alongside the database-backed Spring Data JPA repository.

## Testing

The project includes Core Java unit testing and REST API testing.

### Core Java Unit Tests

Testing areas include:

- Adding books and magazines.
- Preventing duplicate item IDs.
- Searching for library items.
- Handling item-not-found exceptions.
- Issuing and returning items.
- Validating invalid item IDs.
- Rejecting blank titles and author names.
- Rejecting invalid magazine details.
- Testing generic repository CRUD operations.

### Database and API Testing

The following scenarios have been manually verified during development:

- Successful Book creation.
- Successful Magazine creation.
- Retrieving all library items.
- Searching library items by title.
- Retrieving available items using JPQL.
- Issuing and returning library items.
- Persistent storage after application restart.
- Rejecting duplicate item IDs with HTTP 400.
- Handling a missing item with HTTP 404.

Run automated tests using:

```bash
mvn test
```

## Design Notes

- The project follows a layered architecture consisting of Controller, Service, Repository, Model, DTO, and Exception layers.
- `LibraryItem` acts as the abstract parent entity.
- `Book` and `Magazine` inherit common properties.
- `Borrowable` defines the contract for issuing and returning library items.
- `LibraryService` manages business logic and validation.
- `LibraryItemRepository` handles database operations using Spring Data JPA.
- Hibernate manages entity persistence and object-relational mapping.
- JPQL is used for custom database queries.
- `GlobalExceptionHandler` centralizes REST API error handling.
- Database credentials are provided through environment variables.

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
- Spring Boot application development.
- REST API development.
- Spring Data JPA and Hibernate.
- Entity mapping and inheritance strategies.
- MySQL database integration.
- Custom JPQL queries.
- Environment-based configuration.
- Maven project management.
- Git and GitHub version control.

## Author

**Prachi Sunil Gavali**

B.Tech – Information Technology
