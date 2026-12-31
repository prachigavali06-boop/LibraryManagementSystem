
package com.prachi.librarymanagementsystem.controller;

import com.prachi.librarymanagementsystem.dto.BookRequest;
import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.Magazine;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.service.LibraryService;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@CrossOrigin(origins = "http://localhost:5173")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping
    public String getLibrary() {
        return "Welcome to Library Management System API!";
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/search")
    public List<LibraryItem> searchItems(
            @RequestParam
            @NotBlank(message = "Search title cannot be empty")
            @Size(max = 100, message = "Search title cannot exceed 100 characters")
            String title) {

        return libraryService.searchItemsByTitle(title);
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/items/{id}")
    public LibraryItem getItemById(@PathVariable int id) {
        return libraryService.searchItem(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/books")
    public ResponseEntity<String> addBook(@RequestBody BookRequest request) {

        if (request.getItemId() == null || request.getItemId() <= 0) {
            return ResponseEntity.badRequest().body("Invalid Book ID");
        }

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            return ResponseEntity.badRequest().body("Book title is required");
        }

        if (request.getAuthor() == null || request.getAuthor().isBlank()) {
            return ResponseEntity.badRequest().body("Author name is required");
        }

        Book book = new Book(
                request.getItemId(),
                request.getTitle(),
                request.getAuthor()
        );

        if (request.getAvailable() != null) {
            book.setAvailable(request.getAvailable());
        }

        libraryService.addBook(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Book added successfully!");
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/items")
    public List<LibraryItem> getAllItems() {
        return libraryService.getAllItems();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/magazines")
    public ResponseEntity<String> addMagazine(
            @RequestBody Magazine magazine) {

        if (magazine.getItemId() <= 0 ||
                magazine.getTitle() == null ||
                magazine.getTitle().isBlank() ||
                magazine.getPublisher() == null ||
                magazine.getPublisher().isBlank() ||
                magazine.getIssueNumber() <= 0) {

            return ResponseEntity.badRequest()
                    .body("Invalid magazine details");
        }

        libraryService.addMagazine(magazine);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Magazine added successfully!");
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PutMapping("/items/{id}/issue")
    public ResponseEntity<String> issueItem(@PathVariable int id) {
        libraryService.issueItem(id);
        return ResponseEntity.ok("Item issued successfully!");
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PutMapping("/items/{id}/return")
    public ResponseEntity<String> returnItem(@PathVariable int id) {
        libraryService.returnItem(id);
        return ResponseEntity.ok("Item returned successfully!");
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/available")
    public List<LibraryItem> getAvailableItems() {
        return libraryService.getAvailableItems();
    }
}
