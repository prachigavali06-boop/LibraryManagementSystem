# LibraryManagementSystem

A Java-based Library Management System developed using Core Java, Maven, and Spring Boot. This project demonstrates object-oriented programming, generic repositories, Java Collections Framework, REST API development, request validation, exception handling, logging, and automated testing.

The application supports different types of library items, including Books and Magazines, using inheritance, abstraction, encapsulation, and polymorphism. It implements generic repositories using Map, Set, and sorted List collections.

The project also provides a **Spring Boot REST API** that allows clients to interact with the library management system through HTTP requests. It supports query parameters, request validation, centralized exception handling, and Cross-Origin Resource Sharing (CORS).

## Features

### Core Java Features

- **Add Library Items:** Add books and magazines with unique IDs and required details.
- **Display Library Items:** View all books and magazines with their current availability status.
- **Search Items:** Search for library items using their unique ID.
- **Issue Items:** Issue available books and magazines.
- **Return Items:** Return previously issued library items.
- **Generic Repository:** Implement reusable CRUD operations using Java Generics.
- **Multiple Collection Implementations:** Manage data using HashMap, HashSet, and sorted ArrayList.
- **Input Validation:** Validate item IDs, titles, authors, publishers, magazine issue numbers, and duplicate entries.
- **Exception Handling:** Handle missing library items using custom exception handling.
- **Logging:** Record application events, warnings, and errors using SLF4J and Logback.
- **Unit Testing:** Verify application functionality and edge cases using JUnit 5.

### Spring Boot REST API Features

- **REST Controller:** Expose library operations through HTTP endpoints.
- **Query Parameters:** Search library items using request parameters.
- **Path Variables:** Retrieve library items using their unique IDs.
- **Request Validation:** Validate search titles using `@NotBlank` and `@Size`.
- **Centralized Exception Handling:** Handle validation errors and incorrect input types using `@RestControllerAdvice`.
- **Custom Error Responses:** Return structured JSON error responses.
- **CORS Configuration:** Allow requests from the frontend origin `http://localhost:5173`.
- **Automated API Testing:** Test controller behavior using JUnit 5, MockMvc, and Mockito.

## OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Inheritance | `Book` and `Magazine` extend the abstract `LibraryItem` class. |
| Encapsulation | Class fields are private and accessed through appropriate methods. |
| Abstraction | `LibraryItem` is an abstract class, and `Borrowable` defines an interface contract. |
| Polymorphism | The `displayDetails()` method provides different implementations for books and magazines. |

## Technologies Used

- Java (JDK 17+)
- Spring Boot 4.2.1
- Spring Boot Web MVC
- Spring Boot Validation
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
│               ├── LibraryControllerTest.java
│               ├── service/
│               │   └── LibraryServiceTest.java
│               └── repository/
│                   ├── MapRepositoryTest.java
│                   ├── SetRepositoryTest.java
│                   └── SortedListRepositoryTest.java
│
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

### 3. Run the Spring Boot Application

Run `LibraryManagementApplication.java` from IntelliJ IDEA.

The application starts on:

```text
http://localhost:8080
```

### 4. Run the Original Core Java Application

Run `Main.java` from IntelliJ IDEA to execute the console-based application.

### 5. Run Unit and API Tests

Execute the following command from the project root:

```bash
mvn test
```

Alternatively, run the Maven `test` lifecycle goal from IntelliJ IDEA's Maven tool window.

## REST API Documentation

Base URL:

```text
http://localhost:8080/api/library
```

### Available Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/library/library` | Display API welcome message |
| GET | `/api/library/search?title=java` | Search items by title |
| GET | `/api/library/items/{id}` | Retrieve an item by its ID |

### 1. Welcome Endpoint

**Request:**

```http
GET http://localhost:8080/api/library/library
```

**Description:** Returns a welcome message from the Library Management System API.

### 2. Search Library Items

**Request:**

```http
GET http://localhost:8080/api/library/search?title=java
```

**Description:** Searches for library items whose titles contain the provided search text.

**Query Parameter:**

| Parameter | Type | Validation |
|---|---|---|
| `title` | String | Cannot be blank |
| `title` | String | Maximum 100 characters |

**Example valid response:**

```json
[]
```

An empty array indicates that no matching items are currently available in the in-memory repository.

### 3. Retrieve Library Item by ID

**Request:**

```http
GET http://localhost:8080/api/library/items/101
```

**Description:** Retrieves a library item using its unique ID.

The ID must be a valid integer.

## Request Validation and Error Handling

The REST API validates incoming request parameters to prevent invalid input.

### Validation Rules

- Search title cannot be empty.
- Search title cannot contain only whitespace.
- Search title cannot exceed 100 characters.
- Item ID must be a valid integer.
- Extremely large IDs outside the integer range are rejected.

### HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request processed successfully |
| 400 Bad Request | Invalid, missing, or incorrectly formatted input |
| 500 Internal Server Error | Unexpected server-side error |

### Example Error Response

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid request parameter. Please check your input."
}
```

### Exception Handling

The application uses `GlobalExceptionHandler` with `@RestControllerAdvice` to handle:

- Request validation errors.
- Invalid parameter types.
- Incorrectly formatted input.

`ErrorResponse` provides a consistent JSON structure for handled errors.

## CORS Configuration

The REST controller uses `@CrossOrigin` to allow requests from the frontend development server.

Configured origin:

```text
http://localhost:5173
```

This allows a frontend application running on the configured origin to communicate with the backend REST API.

## Collections Framework and Generic Repositories

Implemented a reusable generic repository system using Java Generics and the Collections Framework.

### 1. GenericRepository

- Created `GenericRepository<T, ID>` as a common repository interface.
- Defines CRUD operations: add, find, update, delete, and find all.
- Allows different data types and identifier types through generics.

### 2. MapRepository

- Uses `HashMap<ID, T>` for storing library items.
- Uses unique IDs as keys for efficient lookup.
- Supports adding, searching, updating, deleting, and retrieving records.

### 3. SetRepository

- Uses `HashSet<T>` to maintain a collection of unique objects.
- Implements ID-based searching and duplicate checking.
- Supports standard repository operations.

### 4. SortedListRepository

- Uses `ArrayList<T>` with a `Comparator<T>`.
- Maintains records in sorted order after adding or updating items.
- Supports searching and other CRUD operations.

### 5. Generic Design

- Uses `Function<T, ID>` to extract identifiers from objects.
- Uses defensive copies when returning collections.
- Separates repository data operations from service-level business logic.

**LibraryService currently uses MapRepository for its library item storage. SetRepository and SortedListRepository provide alternative generic repository implementations and are tested independently.**

## Testing

JUnit 5, Mockito, and Spring MockMvc are used to verify application functionality.

### Core Java Unit Tests

- Adding books and magazines successfully.
- Preventing duplicate item IDs across different item types.
- Searching for library items.
- Handling item-not-found exceptions.
- Issuing and returning books.
- Issuing and returning magazines.
- Preventing repeated issue and return operations.
- Validating invalid item IDs.
- Rejecting blank titles and author names.
- Rejecting blank magazine publishers.
- Rejecting invalid magazine issue numbers.
- Handling null library item inputs.
- Testing generic repository CRUD operations.
- Testing empty repositories and null inputs.
- Testing large datasets.
- Checking generic type safety.

### Spring Boot REST API Tests

Controller tests verify:

1. Valid search title returns HTTP 200.
2. Empty search title returns HTTP 400.
3. Whitespace-only search title returns HTTP 400.
4. Search title exceeding 100 characters returns HTTP 400.
5. Missing search title returns HTTP 400.
6. Non-numeric item ID returns HTTP 400.
7. Extremely large item ID returns HTTP 400.

### Test Execution

Run all project tests using:

```bash
mvn test
```

Alternatively, execute the Maven `test` lifecycle goal through IntelliJ IDEA.

**Latest verified build status: SUCCESS.**

## Design Notes

- `LibraryItem` acts as the common abstract parent class for library entities.
- `Book` and `Magazine` inherit common properties such as item ID, title, and availability.
- `Borrowable` defines the contract for issuing and returning library items.
- `GenericRepository<T, ID>` defines common CRUD operations.
- `MapRepository`, `SetRepository`, and `SortedListRepository` provide different collection-based storage implementations.
- `LibraryService` uses `MapRepository` to manage library items and handles business logic and validation.
- `LibraryController` exposes library functionality through REST endpoints.
- Constructor injection is used to provide `LibraryService` to the controller.
- Runtime polymorphism allows each library item to display its own details.
- Repository classes handle data storage operations, while the service layer manages application-level validation and logging.
- Custom exception handling manages missing library item searches.
- `GlobalExceptionHandler` centralizes REST API error handling.
- Request validation ensures that invalid query parameters are rejected.
- CORS configuration controls which frontend origin can access the API.

### Current Storage Limitation

The application currently uses in-memory collection-based storage through `MapRepository`.

- Data is not permanently stored.
- Library items are lost when the application restarts.
- Database integration is not implemented yet.

## Learning Outcomes

Through this project, I gained practical experience with:

- Java OOP concepts: Inheritance, Encapsulation, Polymorphism, and Abstraction.
- Abstract classes and interfaces.
- Java Generics and generic repository design.
- Collections Framework: List, Set, and Map.
- HashMap, HashSet, and ArrayList.
- Functional interfaces and Lambda-related concepts.
- Comparator and sorting.
- Input validation and exception handling.
- Custom exception creation.
- Logging using SLF4J and Logback.
- Writing unit tests using JUnit 5 and Mockito.
- Spring Boot application development.
- Building REST APIs using Spring Web MVC.
- Handling query parameters and path variables.
- Request validation using Jakarta Bean Validation.
- Centralized exception handling using `@RestControllerAdvice`.
- API testing using MockMvc.
- Configuring CORS.
- Maven project management.
- Git and GitHub version control.

## Author

**Prachi Sunil Gavali**

B.Tech – Information Technology
