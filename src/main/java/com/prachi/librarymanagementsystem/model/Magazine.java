
package com.prachi.librarymanagementsystem.model;

import com.prachi.librarymanagementsystem.interfaces.Borrowable;
import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Entity
@DiscriminatorValue("MAGAZINE")
public class Magazine extends LibraryItem implements Borrowable {

    private static final Logger logger =
            LoggerFactory.getLogger(Magazine.class);

    private String publisher;
    private int issueNumber;

    // Required by Hibernate
    protected Magazine() {
    }

    public Magazine(int itemId, String title,
                    String publisher, int issueNumber) {
        super(itemId, title);
        this.publisher = publisher;
        this.issueNumber = issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public void issueItem() {
        if (!isAvailable()) {
            logger.warn("Magazine is already issued: {}", getTitle());
            return;
        }

        setAvailable(false);
        logger.info("Magazine issued successfully: {}", getTitle());
    }

    @Override
    public void returnItem() {
        if (isAvailable()) {
            logger.warn("Magazine is already available: {}", getTitle());
            return;
        }

        setAvailable(true);
        logger.info("Magazine returned successfully: {}", getTitle());
    }

    @Override
    public void displayDetails() {
        System.out.println(
                "Magazine ID: " + getItemId() +
                        ", Title: " + getTitle() +
                        ", Publisher: " + publisher +
                        ", Issue Number: " + issueNumber +
                        ", Available: " + isAvailable()
        );
    }
}
