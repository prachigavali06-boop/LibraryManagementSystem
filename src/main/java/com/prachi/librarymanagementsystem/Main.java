
package com.prachi.librarymanagementsystem;

import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.service.LibraryService;
import com.prachi.librarymanagementsystem.exception.BookNotFoundException;

public class Main {

    public static void main(String[] args) {

        LibraryService libraryService = new LibraryService();

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");

        // Add books
        System.out.println("\n--- Adding Books ---");

        libraryService.addBook(new Book(101, "Java Programming", "James Gosling"));
        libraryService.addBook(new Book(102, "Effective Java", "Joshua Bloch"));
        libraryService.addBook(new Book(103, "Clean Code", "Robert Martin"));

        // Display all books
        System.out.println("\n--- Display All Books ---");
        libraryService.displayBooks();

        // Search for a book
        System.out.println("\n--- Searching Book ---");

        try {
            Book book = libraryService.searchBook(101);
            System.out.println("Book Found: " + book.getTitle());
        } catch (BookNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Issue a book
        System.out.println("\n--- Issuing Book ---");

        try {
            libraryService.issueBook(101);
            System.out.println("Book issued successfully!");
        } catch (BookNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Return a book
        System.out.println("\n--- Returning Book ---");

        try {
            libraryService.returnBook(101);
            System.out.println("Book returned successfully!");
        } catch (BookNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Test exception handling
        System.out.println("\n--- Testing Exception Handling ---");

        try {
            libraryService.searchBook(999);
        } catch (BookNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Display final book status
        System.out.println("\n--- Final Library Status ---");
        libraryService.displayBooks();

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}
