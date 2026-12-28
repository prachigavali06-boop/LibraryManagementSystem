# Design Notes – Library Management System

## 1. Architecture
The project follows a layered architecture:
- Controller: Handles REST API requests.
- Service: Contains business logic and validation.
- Repository: Communicates with MySQL using Spring Data JPA.
- Model: Represents Book, Magazine and LibraryItem entities.
- Exception: Handles application errors globally.

## 2. Database Design
- MySQL is used as the relational database.
- Hibernate manages entity mapping.
- LibraryItem uses SINGLE_TABLE inheritance.
- Book and Magazine are stored in the library_item table.
- Item ID is the primary key.

## 3. Query Design
Custom JPQL queries are used for:
- Searching items by title.
- Retrieving available library items.

## 4. Error Handling
- HTTP 400 for invalid input and duplicate IDs.
- HTTP 404 when an item is not found.
- GlobalExceptionHandler handles exceptions.

## 5. Configuration
Database URL, username and password are configured through environment variables instead of hardcoding credentials.