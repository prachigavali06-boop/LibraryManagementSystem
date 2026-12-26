
package com.prachi.librarymanagementsystem.repository;

import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SortedListRepositoryTest {

    private SortedListRepository<LibraryItem, Integer> createRepository() {
        return new SortedListRepository<>(
                LibraryItem::getItemId,
                Comparator.comparingInt(LibraryItem::getItemId)
        );
    }

    @Test
    void testAddAndFindBook() {
        var repository = createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));

        assertEquals("Java Basics", repository.findById(101).getTitle());
    }

    @Test
    void testAddAndFindMagazine() {
        var repository = createRepository();

        repository.add(new Magazine(201, "Tech Today", "Tech Publications", 5));

        assertInstanceOf(Magazine.class, repository.findById(201));
    }

    @Test
    void testItemsAreSortedById() {
        var repository = createRepository();

        repository.add(new Book(103, "C++ Basics", "Author A"));
        repository.add(new Book(101, "Java Basics", "Author B"));
        repository.add(new Magazine(102, "Tech Today", "Publisher", 5));

        List<LibraryItem> items = repository.findAll();

        assertEquals(101, items.get(0).getItemId());
        assertEquals(102, items.get(1).getItemId());
        assertEquals(103, items.get(2).getItemId());
    }

    @Test
    void testDuplicateId() {
        var repository = createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));
        repository.add(new Magazine(101, "Tech Today", "Publisher", 5));

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testDeleteItem() {
        var repository = createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));
        repository.delete(101);

        assertNull(repository.findById(101));
    }

    @Test
    void testUpdateItemMaintainsSorting() {
        var repository = createRepository();

        repository.add(new Book(101, "Java Basics", "Author A"));
        repository.add(new Book(103, "C++ Basics", "Author B"));

        repository.update(103, new Book(103, "Advanced C++", "Author B"));

        assertEquals(101, repository.findAll().get(0).getItemId());
        assertEquals("Advanced C++", repository.findById(103).getTitle());
    }

    @Test
    void testEmptyRepository() {
        var repository = createRepository();

        assertTrue(repository.findAll().isEmpty());
        assertNull(repository.findById(999));
    }
    @Test
    void testLargeDataset() {
        var repository = createRepository();

        for (int i = 10000; i >= 1; i--) {
            repository.add(
                    new Book(i, "Book " + i, "Author " + i)
            );
        }

        assertEquals(10000, repository.findAll().size());
        assertEquals(1, repository.findAll().get(0).getItemId());
        assertEquals(10000,
                repository.findAll().get(9999).getItemId());
    }

    @Test
    void testNullInput() {
        var repository = createRepository();

        repository.add(null);

        assertTrue(repository.findAll().isEmpty());
    }
}
