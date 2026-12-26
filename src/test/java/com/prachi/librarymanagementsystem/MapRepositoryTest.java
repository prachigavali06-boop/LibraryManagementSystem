
package com.prachi.librarymanagementsystem.repository;

import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapRepositoryTest {

    private MapRepository<LibraryItem, Integer> createRepository() {
        return new MapRepository<>(LibraryItem::getItemId);
    }

    @Test
    void testAddAndFindBook() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        Book book = new Book(101, "Java Basics", "James Gosling");

        repository.add(book);

        LibraryItem result = repository.findById(101);

        assertNotNull(result);
        assertEquals("Java Basics", result.getTitle());
    }

    @Test
    void testAddAndFindMagazine() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        Magazine magazine = new Magazine(
                201, "Tech Today", "Tech Publications", 5
        );

        repository.add(magazine);

        LibraryItem result = repository.findById(201);

        assertNotNull(result);
        assertInstanceOf(Magazine.class, result);
    }

    @Test
    void testDuplicateId() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));
        repository.add(new Magazine(
                101, "Tech Today", "Tech Publications", 5
        ));

        assertInstanceOf(Book.class, repository.findById(101));
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testDeleteItem() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));
        repository.delete(101);

        assertNull(repository.findById(101));
    }

    @Test
    void testUpdateItem() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));

        Book updatedBook = new Book(
                101, "Advanced Java", "James Gosling"
        );

        repository.update(101, updatedBook);

        assertEquals("Advanced Java",
                repository.findById(101).getTitle());
    }

    @Test
    void testEmptyRepository() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        assertTrue(repository.findAll().isEmpty());
        assertNull(repository.findById(999));
    }
    @Test
    void testLargeDataset() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        for (int i = 1; i <= 10000; i++) {
            repository.add(
                    new Book(i, "Book " + i, "Author " + i)
            );
        }

        assertEquals(10000, repository.findAll().size());
        assertNotNull(repository.findById(5000));
        assertNotNull(repository.findById(10000));
    }

    @Test
    void testNullInput() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        repository.add(null);

        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void testGenericTypeSafety() {
        MapRepository<LibraryItem, Integer> repository =
                createRepository();

        Book book = new Book(101, "Java Basics", "James Gosling");

        repository.add(book);

        assertThrows(ClassCastException.class, () -> {
            String wrongType = (String) (Object) repository.findById(101);
        });
    }
}
