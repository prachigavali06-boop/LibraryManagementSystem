# LibraryManagementSystem
A Java-based Library Management System developed using Core Java and Maven. This project demonstrates object-oriented programming, book management operations, input validation, custom exception handling, logging, and unit testing.

## Features

- **Add Books:** Add books with unique IDs, titles, and author names.
- **Display Books:** View all available books and their current status.
- **Search Books:** Search for books using their unique ID.
- **Issue Books:** Issue available books to users.
- **Return Books:** Return previously issued books.
- **Input Validation:** Validate book IDs, titles, authors, and duplicate entries.
- **Exception Handling:** Handle missing books using a custom `BookNotFoundException`.
- **Logging:** Record application events using SLF4J and Logback.
- **Unit Testing:** Test application functionality using JUnit 5.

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
│   │   │       ├── model/
│   │   │       │   └── Book.java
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
│               └── LibraryServiceTest.java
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

1. Adding multiple books.
2. Displaying all books.
3. Searching for a book by ID.
4. Issuing and returning books.
5. Handling invalid book IDs and missing books.
6. Logging application events and errors.

## Testing

JUnit 5 is used to test:

- Adding books successfully.
- Preventing duplicate book IDs.
- Searching for books.
- Handling book-not-found exceptions.
- Issuing and returning books.
- Preventing repeated issue and return operations.
- Validating invalid book IDs.
- Rejecting blank titles and author names.
- Handling null book inputs.

## Learning Outcomes

Through this project, I gained practical experience with:

- Java OOP concepts and encapsulation.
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
