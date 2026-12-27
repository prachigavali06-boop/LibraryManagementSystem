
package com.prachi.librarymanagementsystem.service;

import com.prachi.librarymanagementsystem.exception.BookNotFoundException;
import com.prachi.librarymanagementsystem.interfaces.Borrowable;
import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;

import com.prachi.librarymanagementsystem.repository.MapRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {


    private static final Logger logger =
            LoggerFactory.getLogger(LibraryService.class);

    private final MapRepository<LibraryItem, Integer> repository =
            new MapRepository<>(LibraryItem::getItemId);

    public List<LibraryItem> getAllItems() {
        return repository.findAll();
    }

    public List<LibraryItem> searchItemsByTitle(String title) {
        return repository.findAll()
                .stream()
                .filter(item -> item.getTitle()
                        .toLowerCase()
                        .contains(title.toLowerCase()))
                .toList();
    }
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


        if (repository.findById(item.getItemId()) != null) {
            logger.warn("Duplicate Item ID: {}", item.getItemId());
            return;
        }

        repository.add(item);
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

        if (repository.findAll().isEmpty()) {
            System.out.println("No items available in library.");
            return;
        }

        for (LibraryItem item : repository.findAll()) {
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

        LibraryItem item = repository.findById(itemId);

        if (item != null) {
            logger.info("Library item found. ID: {}", itemId);
            return item;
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
