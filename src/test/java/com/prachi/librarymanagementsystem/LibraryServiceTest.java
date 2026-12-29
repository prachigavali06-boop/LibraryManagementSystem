package com.prachi.librarymanagementsystem.service;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyInt;
import com.prachi.librarymanagementsystem.exception.BookNotFoundException;
import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;
import com.prachi.librarymanagementsystem.repository.LibraryItemRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibraryServiceTest {

    private LibraryItemRepository repository;
    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        repository = mock(LibraryItemRepository.class);
        libraryService = new LibraryService(repository);
    }

    @Test
    void testAddBook() {
        Book book = new Book(101, "Java Programming", "James Gosling");

        when(repository.existsById(101)).thenReturn(false);
        when(repository.save(book)).thenReturn(book);

        libraryService.addBook(book);

        verify(repository).save(book);
    }

    @Test
    void testDuplicateBookId() {
        Book book = new Book(101, "Java Programming", "James Gosling");

        when(repository.existsById(101)).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(book));

        verify(repository, never()).save(any());
    }

    @Test
    void testSearchBook() {
        Book book = new Book(102, "Effective Java", "Joshua Bloch");

        when(repository.findById(102))
                .thenReturn(Optional.of(book));

        Book result = libraryService.searchBook(102);

        assertNotNull(result);
        assertEquals("Effective Java", result.getTitle());
        assertEquals(102, result.getItemId());
    }

    @Test
    void testBookNotFoundException() {
        when(repository.findById(999))
                .thenReturn(Optional.empty());

        BookNotFoundException exception = assertThrows(
                BookNotFoundException.class,
                () -> libraryService.searchBook(999)
        );

        assertEquals(
                "Library item with ID 999 not found.",
                exception.getMessage()
        );
    }

    @Test
    void testIssueBook() {
        Book book = new Book(103, "Clean Code", "Robert Martin");

        when(repository.findById(103))
                .thenReturn(Optional.of(book));

        libraryService.issueBook(103);

        assertFalse(book.isAvailable());
        verify(repository).save(book);
    }

    @Test
    void testReturnBook() {
        Book book = new Book(104, "Head First Java", "Kathy Sierra");

        book.setAvailable(false);

        when(repository.findById(104))
                .thenReturn(Optional.of(book));

        libraryService.returnBook(104);

        assertTrue(book.isAvailable());
        verify(repository).save(book);
    }

    @Test
    void testIssueAlreadyIssuedBook() {
        Book book = new Book(105, "Java Basics", "John Smith");

        book.setAvailable(false);

        when(repository.findById(105))
                .thenReturn(Optional.of(book));

        libraryService.issueBook(105);

        assertFalse(book.isAvailable());
    }

    @Test
    void testReturnAlreadyAvailableBook() {
        Book book = new Book(106, "Spring Boot Basics", "Craig Walls");

        when(repository.findById(106))
                .thenReturn(Optional.of(book));

        libraryService.returnBook(106);

        assertTrue(book.isAvailable());
    }

    @Test
    void testInvalidBookId() {
        Book book = new Book(0, "Java Programming", "James Gosling");

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(book));
    }

    @Test
    void testBlankBookTitle() {
        Book book = new Book(107, "   ", "James Gosling");

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(book));
    }

    @Test
    void testBlankAuthorName() {
        Book book = new Book(108, "Java Programming", "   ");

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(book));
    }

    @Test
    void testAddNullBook() {
        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(null));

        verify(repository, never()).save(any());
    }

    @Test
    void testAddMagazine() {
        Magazine magazine = new Magazine(
                201, "Tech Today", "Tech Publications", 5
        );

        when(repository.existsById(201)).thenReturn(false);
        when(repository.save(magazine)).thenReturn(magazine);

        libraryService.addMagazine(magazine);

        verify(repository).save(magazine);
    }

    @Test
    void testIssueAndReturnMagazine() {
        Magazine magazine = new Magazine(
                202, "Science Today", "Science Publications", 10
        );

        when(repository.findById(202))
                .thenReturn(Optional.of(magazine));

        libraryService.issueItem(202);

        assertFalse(magazine.isAvailable());

        libraryService.returnItem(202);

        assertTrue(magazine.isAvailable());
    }

    @Test
    void testDuplicateIdAcrossBookAndMagazine() {
        Book book = new Book(301, "Java Basics", "James Gosling");

        when(repository.existsById(301)).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addBook(book));

        Magazine magazine = new Magazine(
                301, "Tech Today", "Tech Publications", 5
        );

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addMagazine(magazine));
    }

    @Test
    void testBlankMagazinePublisher() {
        Magazine magazine = new Magazine(
                401, "Tech Today", "", 5
        );

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addMagazine(magazine));
    }

    @Test
    void testInvalidMagazineIssueNumber() {
        Magazine magazine = new Magazine(
                402, "Science Today", "Science Publications", -1
        );

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addMagazine(magazine));
    }


    @Test
    void testAddNullMagazine() {
        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addMagazine(null));

        verify(repository, never()).save(any());
    }

    @Test
    void testBlankMagazineTitle() {
        Magazine magazine = new Magazine(
                403, "   ", "Science Publications", 10
        );

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addMagazine(magazine));

        verify(repository, never()).save(any());
    }

    @Test
    void testIssueNonExistentItem() {
        when(repository.findById(999)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class,
                () -> libraryService.issueItem(999));
    }

    @Test
    void testReturnNonExistentItem() {
        when(repository.findById(999)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class,
                () -> libraryService.returnItem(999));
    }

    @Test
    void testInvalidMagazineDoesNotAccessRepository() {
        Magazine magazine = new Magazine(
                404, "Science Today", "   ", 10
        );

        assertThrows(IllegalArgumentException.class,
                () -> libraryService.addMagazine(magazine));

        verifyNoInteractions(repository);
    }

    @Test
    void testGetAllItems() {
        List<LibraryItem> items = List.of(
                new Book(501, "Java Basics", "James Gosling"),
                new Magazine(502, "Science Today", "Science Publications", 5)
        );

        when(repository.findAll()).thenReturn(items);

        assertEquals(items, libraryService.getAllItems());
    }

    @Test
    void testGetAvailableItems() {
        List<LibraryItem> items = List.of(
                new Book(501, "Java Basics", "James Gosling")
        );

        when(repository.findAvailableItems()).thenReturn(items);

        assertEquals(items, libraryService.getAvailableItems());
    }

    @Test
    void testSearchItemsByTitle() {
        List<LibraryItem> items = List.of(
                new Book(501, "Java Basics", "James Gosling")
        );

        when(repository.searchByTitle("Java"))
                .thenReturn(items);

        assertEquals(items, libraryService.searchItemsByTitle("Java"));
    }

}
