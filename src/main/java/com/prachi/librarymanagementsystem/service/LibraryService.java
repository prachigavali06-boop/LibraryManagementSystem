
package com.prachi.librarymanagementsystem.service;

import com.prachi.librarymanagementsystem.exception.BookNotFoundException;
import com.prachi.librarymanagementsystem.interfaces.Borrowable;
import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;
import com.prachi.librarymanagementsystem.repository.LibraryItemRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {
    public List<LibraryItem> getAvailableItems() {
        return repository.findAvailableItems();
    }

    private static final Logger logger =
            LoggerFactory.getLogger(LibraryService.class);

    private final LibraryItemRepository repository;

    // Constructor injection
    public LibraryService(LibraryItemRepository repository) {
        this.repository = repository;
    }

    // Retrieve all items from MySQL
    public List<LibraryItem> getAllItems() {
        return repository.findAll();
    }

    // Search items using custom JPQL query
    public List<LibraryItem> searchItemsByTitle(String title) {
        return repository.searchByTitle(title);
    }

    // Add any library item
    public void addItem(LibraryItem item) {

        if (item == null) {
            throw new IllegalArgumentException(
                    "Library item cannot be null."
            );
        }

        if (item.getItemId() <= 0) {
            throw new IllegalArgumentException(
                    "Item ID must be greater than zero."
            );
        }

        if (item.getTitle() == null || item.getTitle().isBlank()) {
            throw new IllegalArgumentException(
                    "Item title cannot be empty."
            );
        }

        if (item instanceof Book book &&
                (book.getAuthor() == null || book.getAuthor().isBlank())) {
            throw new IllegalArgumentException(
                    "Author name cannot be empty."
            );
        }

        if (item instanceof Magazine magazine) {

            if (magazine.getPublisher() == null ||
                    magazine.getPublisher().isBlank()) {
                throw new IllegalArgumentException(
                        "Magazine publisher cannot be empty."
                );
            }

            if (magazine.getIssueNumber() <= 0) {
                throw new IllegalArgumentException(
                        "Issue number must be greater than zero."
                );
            }
        }

        if (repository.existsById(item.getItemId())) {
            throw new IllegalArgumentException(
                    "Library item with ID " + item.getItemId()
                            + " already exists."
            );
        }

        repository.save(item);

        logger.info("Library item saved successfully. ID: {}",
                item.getItemId());
    }


    public void addBook(Book book) {
        addItem(book);
    }

    public void addMagazine(Magazine magazine) {
        addItem(magazine);
    }

    // Display all library items
    public void displayItems() {

        List<LibraryItem> items = repository.findAll();

        if (items.isEmpty()) {
            System.out.println("No items available in library.");
            return;
        }

        for (LibraryItem item : items) {
            item.displayDetails();
            System.out.println("----------------------");
        }
    }

    public void displayBooks() {
        displayItems();
    }

    // Search any item by ID
    public LibraryItem searchItem(int itemId) {

        return repository.findById(itemId)
                .orElseThrow(() -> {
                    logger.error("Library item not found. ID: {}", itemId);

                    return new BookNotFoundException(
                            "Library item with ID " + itemId + " not found."
                    );
                });
    }

    // Search specifically for a book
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
            repository.save(item);
        } else {
            logger.warn("Item cannot be borrowed. ID: {}", itemId);
        }
    }

    // Return any library item
    public void returnItem(int itemId) {

        LibraryItem item = searchItem(itemId);

        if (item instanceof Borrowable borrowable) {
            borrowable.returnItem();
            repository.save(item);
        } else {
            logger.warn("Item cannot be returned. ID: {}", itemId);
        }
    }

    public void issueBook(int bookId) {
        issueItem(bookId);
    }

    public void returnBook(int bookId) {
        returnItem(bookId);
    }
}
