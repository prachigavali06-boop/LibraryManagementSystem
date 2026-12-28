
package com.prachi.librarymanagementsystem.model;

import com.prachi.librarymanagementsystem.interfaces.Borrowable;
import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Entity
@DiscriminatorValue("BOOK")
public class Book extends LibraryItem implements Borrowable {

    private static final Logger logger =
            LoggerFactory.getLogger(Book.class);

    private String author;

    // Required by Hibernate
    protected Book() {
    }

    public Book(int bookId, String title, String author) {
        super(bookId, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public void issueItem() {
        if (!isAvailable()) {
            logger.warn("Book is already issued: {}", getTitle());
            return;
        }

        setAvailable(false);
        logger.info("Book issued successfully: {}", getTitle());
    }

    @Override
    public void returnItem() {
        if (isAvailable()) {
            logger.warn("Book is already available: {}", getTitle());
            return;
        }

        setAvailable(true);
        logger.info("Book returned successfully: {}", getTitle());
    }

    @Override
    public void displayDetails() {
        System.out.println(
                "Book ID: " + getItemId() +
                        ", Title: " + getTitle() +
                        ", Author: " + author +
                        ", Available: " + isAvailable()
        );
    }
}
