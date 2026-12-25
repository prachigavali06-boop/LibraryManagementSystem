
package com.prachi.librarymanagementsystem.service;

import com.prachi.librarymanagementsystem.exception.BookNotFoundException;
import com.prachi.librarymanagementsystem.interfaces.Borrowable;
import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private static final Logger logger =
            LoggerFactory.getLogger(LibraryService.class);

    private List<LibraryItem> items = new ArrayList<>();

    // Add any library item
    public void addItem(LibraryItem item) {

        if (item == null) {
            logger.warn("Attempted to add a null library item");
            return;
        }

        if (item.getItemId() <= 0) {
            logger.warn("Invalid Item ID: {}", item.getItemId());
            return;
        }

        if (item.getTitle() == null || item.getTitle().isBlank()) {
            logger.warn("Invalid or blank item title");
            return;
        }

        if (item instanceof Book book &&
                (book.getAuthor() == null || book.getAuthor().isBlank())) {
            logger.warn("Invalid or blank author name");
            return;
        }
        if (item instanceof Magazine magazine) {

            if (magazine.getPublisher() == null ||
                    magazine.getPublisher().isBlank()) {

                logger.warn("Invalid or blank magazine publisher");
                return;
            }

            if (magazine.getIssueNumber() <= 0) {
                logger.warn("Invalid magazine issue number");
                return;
            }
        }

        for (LibraryItem existingItem : items) {
            if (existingItem.getItemId() == item.getItemId()) {
                logger.warn("Duplicate Item ID: {}", item.getItemId());
                return;
            }
        }

        items.add(item);
        logger.info("Library item added successfully. ID: {}",
                item.getItemId());
    }

    // Existing methods retained for compatibility
    public void addBook(Book book) {
        addItem(book);
    }

    public void addMagazine(Magazine magazine) {
        addItem(magazine);
    }

    // Display all library items
    public void displayItems() {

        if (items.isEmpty()) {
            System.out.println("No items available in library.");
            return;
        }

        for (LibraryItem item : items) {
            item.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Existing method retained for compatibility
    public void displayBooks() {
        displayItems();
    }

    // Search any library item
    public LibraryItem searchItem(int itemId) {

        for (LibraryItem item : items) {
            if (item.getItemId() == itemId) {
                logger.info("Library item found. ID: {}", itemId);
                return item;
            }
        }

        logger.error("Library item not found. ID: {}", itemId);
        throw new BookNotFoundException(
                "Library item with ID " + itemId + " not found."
        );
    }

    // Existing book-specific search method
    public Book searchBook(int bookId) {

        LibraryItem item = searchItem(bookId);

        if (item instanceof Book book) {
            return book;
        }

        throw new BookNotFoundException(
                "Book with ID " + bookId + " not found."
        );
    }

    // Issue any library item
    public void issueItem(int itemId) {

        LibraryItem item = searchItem(itemId);

        if (item instanceof Borrowable borrowable) {
            borrowable.issueItem();
        } else {
            logger.warn("Item cannot be borrowed. ID: {}", itemId);
        }
    }

    // Return any library item
    public void returnItem(int itemId) {

        LibraryItem item = searchItem(itemId);

        if (item instanceof Borrowable borrowable) {
            borrowable.returnItem();
        } else {
            logger.warn("Item cannot be returned. ID: {}", itemId);
        }
    }

    // Existing methods retained for compatibility
    public void issueBook(int bookId) {
        issueItem(bookId);
    }

    public void returnBook(int bookId) {
        returnItem(bookId);
    }
}
