package com.prachi.librarymanagementsystem.controller;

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
}
