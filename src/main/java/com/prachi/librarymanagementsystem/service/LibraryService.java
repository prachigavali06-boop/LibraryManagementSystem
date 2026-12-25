package com.prachi.librarymanagementsystem.service;
import com.prachi.librarymanagementsystem.exception.BookNotFoundException;
import com.prachi.librarymanagementsystem.model.Book;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private static final Logger logger =
            LoggerFactory.getLogger(LibraryService.class);
    private List<Book> books = new ArrayList<>();

    // Add a book

    public void addBook(Book book) {
        if (book == null) {
            logger.warn("Attempted to add a null book");
            return;
        }

        if (book.getBookId() <= 0) {
            logger.warn("Invalid Book ID: {}", book.getBookId());
            System.out.println("Invalid Book ID.");
            return;
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            logger.warn("Invalid or blank author name.");
            System.out.println("Author name cannot be empty.");
            return;
        }
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            logger.warn("Invalid or blank book title.");
            System.out.println("Book title cannot be empty.");
            return;
        }


        for (Book existingBook : books) {

            if (existingBook.getBookId() == book.getBookId()) {
                logger.warn("Duplicate Book ID: {}", book.getBookId());
                return;
            }
        }

        books.add(book);

        logger.info("Book added successfully. ID: {}", book.getBookId());
    }


    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in library.");
            return;
        }
        for(Book book:books){
            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Available: " + book.isAvailable());

            System.out.println("----------------------");
        }
    }

    public Book searchBook(int bookId) {
        for(Book book:books) {
            if (book.getBookId() == bookId) {
                logger.info("Book found. ID: {}", bookId);
                return book;
            }
        }
        logger.error("Book not found. ID: {}", bookId);
        throw new BookNotFoundException("Book with ID " + bookId + " not found.");

    }
    public void issueBook(int bookId) {
    Book book=searchBook(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (!book.isAvailable()) {
            logger.warn("Book is already issued. ID: {}", bookId);
            return;
        }
        book.setAvailable(false);

        logger.info("Book issued successfully. ID: {}", bookId);
    }

    public void returnBook(int bookId) {
        Book book=searchBook(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (book.isAvailable()) {
            System.out.println("Book is already available!");
            return;
        }
        book.setAvailable(true);
        logger.info("Book returned successfully. ID: {}", bookId);
    }
    }
