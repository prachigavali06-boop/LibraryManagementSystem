
package com.prachi.librarymanagementsystem.repository;

import com.prachi.librarymanagementsystem.model.LibraryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface LibraryItemRepository
        extends JpaRepository<LibraryItem, Integer> {

    // Search library items by title using JPQL
    @Query("SELECT i FROM LibraryItem i WHERE LOWER(i.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<LibraryItem> searchByTitle(@Param("title") String title);

    // Find all currently available items
    @Query("SELECT i FROM LibraryItem i WHERE i.available = true")
    List<LibraryItem> findAvailableItems();
}
