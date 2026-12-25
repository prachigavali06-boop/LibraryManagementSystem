
package com.prachi.librarymanagementsystem;

import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.Magazine;
import com.prachi.librarymanagementsystem.service.LibraryService;

public class Main {

    public static void main(String[] args) {

        LibraryService libraryService = new LibraryService();

        // Create library items
        Book book1 = new Book(101, "Java Basics", "James Gosling");
        Book book2 = new Book(102, "Effective Java", "Joshua Bloch");

        Magazine magazine1 = new Magazine(
                201, "Tech Today", "Tech Publications", 5
        );

        // Add items
        libraryService.addItem(book1);
        libraryService.addItem(book2);
        libraryService.addItem(magazine1);

        System.out.println("\n--- All Library Items ---");
        libraryService.displayItems();

        // Issue a book
        System.out.println("\n--- Issue Book ---");
        libraryService.issueItem(101);

        // Issue a magazine
        System.out.println("\n--- Issue Magazine ---");
        libraryService.issueItem(201);

        System.out.println("\n--- Items After Issuing ---");
        libraryService.displayItems();

        // Return a book
        System.out.println("\n--- Return Book ---");
        libraryService.returnItem(101);

        // Return a magazine
        System.out.println("\n--- Return Magazine ---");
        libraryService.returnItem(201);

        // Handle missing item
        System.out.println("\n--- Exception Handling ---");

        try {
            libraryService.searchItem(999);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nLibrary application completed successfully.");
    }
}
