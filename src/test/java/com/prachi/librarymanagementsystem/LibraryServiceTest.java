package com.prachi.librarymanagementsystem.service;
import com.prachi.librarymanagementsystem.model.Magazine;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.exception.BookNotFoundException;
import com.prachi.librarymanagementsystem.model.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {

    @Test
    void testAddBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(101, "Java Programming", "James Gosling");

        // Act
        libraryService.addBook(book);

        // Assert
        Book result = libraryService.searchBook(101);

        assertNotNull(result);
        assertEquals("Java Programming", result.getTitle());
        assertEquals("James Gosling", result.getAuthor());
        assertTrue(result.isAvailable());
    }


    @Test
    void testDuplicateBookId() {

        // Arrange
        LibraryService libraryService = new LibraryService();

        Book book1 = new Book(101, "Java Programming", "James Gosling");
        Book book2 = new Book(101, "Clean Code", "Robert Martin");

        // Act
        libraryService.addBook(book1);
        libraryService.addBook(book2);

        // Assert
        Book result = libraryService.searchBook(101);

        assertEquals("Java Programming", result.getTitle());
    }

    @Test
    void testSearchBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(102, "Effective Java", "Joshua Bloch");

        libraryService.addBook(book);

        // Act
        Book result = libraryService.searchBook(102);

        // Assert
        assertNotNull(result);
        assertEquals(102, result.getItemId());
        assertEquals("Effective Java", result.getTitle());
    }

    @Test
    void testBookNotFoundException() {

        // Arrange
        LibraryService libraryService = new LibraryService();

        // Act & Assert
        BookNotFoundException exception = assertThrows(
                BookNotFoundException.class,
                () -> libraryService.searchBook(999)
        );

        assertEquals("Library item with ID 999 not found.", exception.getMessage());
    }


    @Test
    void testIssueBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(103, "Clean Code", "Robert Martin");

        libraryService.addBook(book);

        // Act
        libraryService.issueBook(103);

        // Assert
        assertFalse(book.isAvailable());
    }


    @Test
    void testReturnBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(104, "Head First Java", "Kathy Sierra");

        libraryService.addBook(book);

        // Act
        libraryService.issueBook(104);
        libraryService.returnBook(104);

        // Assert
        assertTrue(book.isAvailable());
    }

    @Test
    void testIssueAlreadyIssuedBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(105, "Java Basics", "John Smith");

        libraryService.addBook(book);

        // Act
        libraryService.issueBook(105);
        libraryService.issueBook(105);

        // Assert
        assertFalse(book.isAvailable());
    }

    @Test
    void testReturnAlreadyAvailableBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(106, "Spring Boot Basics", "Craig Walls");

        libraryService.addBook(book);

        // Act
        libraryService.returnBook(106);

        // Assert
        assertTrue(book.isAvailable());
    }

    @Test
    void testInvalidBookId() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(0, "Java Programming", "James Gosling");

        // Act
        libraryService.addBook(book);

        // Assert
        assertThrows(
                BookNotFoundException.class,
                () -> libraryService.searchBook(0)
        );
    }


    @Test
    void testBlankBookTitle() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(107, "   ", "James Gosling");

        // Act
        libraryService.addBook(book);

        // Assert
        assertThrows(
                BookNotFoundException.class,
                () -> libraryService.searchBook(107)
        );
    }

    @Test
    void testBlankAuthorName() {

        // Arrange
        LibraryService libraryService = new LibraryService();
        Book book = new Book(108, "Java Programming", "   ");

        // Act
        libraryService.addBook(book);

        // Assert
        assertThrows(
                BookNotFoundException.class,
                () -> libraryService.searchBook(108)
        );
    }


    @Test
    void testAddNullBook() {

        // Arrange
        LibraryService libraryService = new LibraryService();

        // Act & Assert
        assertDoesNotThrow(() -> libraryService.addBook(null));

        assertThrows(
                BookNotFoundException.class,
                () -> libraryService.searchBook(101)
        );
    }

    @Test
    void testAddMagazine() {

        LibraryService libraryService = new LibraryService();

        Magazine magazine = new Magazine(
                201, "Tech Today", "Tech Publications", 5
        );

        libraryService.addMagazine(magazine);

        LibraryItem result = libraryService.searchItem(201);

        assertNotNull(result);
        assertEquals("Tech Today", result.getTitle());
        assertTrue(result.isAvailable());
    }

    @Test
    void testIssueAndReturnMagazine() {

        LibraryService libraryService = new LibraryService();

        Magazine magazine = new Magazine(
                202, "Science Today", "Science Publications", 10
        );

        libraryService.addMagazine(magazine);

        libraryService.issueItem(202);

        assertFalse(magazine.isAvailable());

        libraryService.returnItem(202);

        assertTrue(magazine.isAvailable());
    }

    @Test
    void testDuplicateIdAcrossBookAndMagazine() {

        LibraryService libraryService = new LibraryService();

        Book book = new Book(301, "Java Basics", "James Gosling");

        Magazine magazine = new Magazine(
                301, "Tech Today", "Tech Publications", 5
        );

        libraryService.addBook(book);
        libraryService.addMagazine(magazine);

        LibraryItem result = libraryService.searchItem(301);

        assertTrue(result instanceof Book);
        assertEquals("Java Basics", result.getTitle());
    }

    @Test
    void testBlankMagazinePublisher() {
        LibraryService libraryService = new LibraryService();

        Magazine magazine = new Magazine(
                401, "Tech Today", "", 5
        );

        libraryService.addMagazine(magazine);

        assertThrows(BookNotFoundException.class,
                () -> libraryService.searchItem(401));
    }

    @Test
    void testInvalidMagazineIssueNumber() {
        LibraryService libraryService = new LibraryService();

        Magazine magazine = new Magazine(
                402, "Science Today", "Science Publications", -1
        );

        libraryService.addMagazine(magazine);

        assertThrows(BookNotFoundException.class,
                () -> libraryService.searchItem(402));
    }
}
