package com.prachi.librarymanagementsystem.controller;

import com.prachi.librarymanagementsystem.dto.BookRequest;
import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.Magazine;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.service.LibraryService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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


    @GetMapping("/library")
    public String getLibrary() {
        return "Welcome to Library Management System API!";
    }

    @GetMapping("/search")
    public List<LibraryItem> searchItems(
            @RequestParam
            @NotBlank(message = "Search title cannot be empty")
            @Size(max = 100, message = "Search title cannot exceed 100 characters")
            String title) {

        return libraryService.searchItemsByTitle(title);
    }

    @GetMapping("/items/{id}")
    public LibraryItem getItemById(@PathVariable int id) {
        return libraryService.searchItem(id);
    }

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




    @GetMapping("/items")
    public List<LibraryItem> getAllItems() {
        return libraryService.getAllItems();
    }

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

    @PutMapping("/items/{id}/issue")
    public ResponseEntity<String> issueItem(@PathVariable int id) {
        libraryService.issueItem(id);
        return ResponseEntity.ok("Item issued successfully!");
    }

    @PutMapping("/items/{id}/return")
    public ResponseEntity<String> returnItem(@PathVariable int id) {
        libraryService.returnItem(id);
        return ResponseEntity.ok("Item returned successfully!");
    }

    @GetMapping("/available")
    public List<LibraryItem> getAvailableItems() {
        return libraryService.getAvailableItems();
    }
}
