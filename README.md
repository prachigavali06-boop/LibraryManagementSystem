# LibraryManagementSystem

A Java-based Library Management System developed using Core Java and Maven. This project demonstrates object-oriented programming, library item management, input validation, custom exception handling, logging, and unit testing.

The application supports different types of library items, including Books and Magazines, using inheritance, abstraction, encapsulation, and polymorphism.

## Features

- **Add Library Items:** Add books and magazines with unique IDs and required details.
- **Display Library Items:** View all books and magazines with their current availability status.
- **Search Items:** Search for library items using their unique ID.
- **Issue Items:** Issue available books and magazines.
- **Return Items:** Return previously issued library items.
- **Input Validation:** Validate item IDs, titles, authors, publishers, magazine issue numbers, and duplicate entries.
- **Exception Handling:** Handle missing library items using custom exception handling.
- **Logging:** Record application events, warnings, and errors using SLF4J and Logback.
- **Unit Testing:** Verify application functionality and edge cases using JUnit 5.

## OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Inheritance | `Book` and `Magazine` extend the abstract `LibraryItem` class. |
| Encapsulation | Class fields are private and accessed through appropriate methods. |
| Abstraction | `LibraryItem` is an abstract class, and `Borrowable` defines an interface contract. |
| Polymorphism | The `displayDetails()` method provides different implementations for books and magazines. |

## Technologies Used

- Java (JDK 17+)
- Maven
- JUnit 5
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
│   │   │       ├── Main.java
│   │   │       ├── interfaces/
│   │   │       │   └── Borrowable.java
│   │   │       ├── model/
│   │   │       │   ├── LibraryItem.java
│   │   │       │   ├── Book.java
│   │   │       │   └── Magazine.java
│   │   │       ├── service/
│   │   │       │   └── LibraryService.java
│   │   │       └── exception/
│   │   │           └── BookNotFoundException.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/prachi/librarymanagementsystem/
│               └── service/
│                   └── LibraryServiceTest.java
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

### 3. Run the Application

Run `Main.java` from IntelliJ IDEA.

### 4. Run Unit Tests

Execute the following command from the project root:

```bash
mvn test
```

## Sample Operations

The application demonstrates:

1. Adding multiple books and magazines.
2. Displaying all library items.
3. Searching for items by ID.
4. Issuing and returning books and magazines.
5. Handling invalid IDs and missing library items.
6. Rejecting invalid item details.
7. Logging successful operations, warnings, and errors.

## Testing

JUnit 5 is used to test:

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

**Total: 17 unit tests passing.**

## Design Notes

- `LibraryItem` acts as the common abstract parent class for library entities.
- `Book` and `Magazine` inherit common properties such as item ID, title, and availability.
- `Borrowable` defines the contract for issuing and returning library items.
- `LibraryService` manages different item types using `List<LibraryItem>`.
- Runtime polymorphism allows each library item to display its own details.
- Input validation prevents invalid records from being added.
- Logging helps track application activities and errors.
- Custom exception handling manages missing library item searches.

## Learning Outcomes

Through this project, I gained practical experience with:

- Java OOP concepts: Inheritance, Encapsulation, Polymorphism, and Abstraction.
- Abstract classes and interfaces.
- Collections Framework (`ArrayList`).
- Input validation and exception handling.
- Custom exception creation.
- Logging using SLF4J and Logback.
- Writing unit tests using JUnit 5.
- Maven project management.
- Git and GitHub version control.

## Author

**Prachi Sunil Gavali**

B.Tech – Information Technology

GitHub: [prachigavali06-boop](https://github.com/prachigavali06-boop)
