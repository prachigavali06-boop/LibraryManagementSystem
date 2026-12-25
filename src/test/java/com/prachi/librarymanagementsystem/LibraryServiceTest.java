package com.prachi.librarymanagementsystem.service;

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
        assertEquals(102, result.getBookId());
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

        assertEquals("Book with ID 999 not found.", exception.getMessage());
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

}
