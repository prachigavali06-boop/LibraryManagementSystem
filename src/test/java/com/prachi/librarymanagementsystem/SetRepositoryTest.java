
package com.prachi.librarymanagementsystem.repository;

import com.prachi.librarymanagementsystem.model.Book;
import com.prachi.librarymanagementsystem.model.LibraryItem;
import com.prachi.librarymanagementsystem.model.Magazine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetRepositoryTest {

    private SetRepository<LibraryItem, Integer> createRepository() {
        return new SetRepository<>(LibraryItem::getItemId);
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
    void testDuplicateId() {
        var repository = createRepository();

        repository.add(new Book(101, "Java Basics", "James Gosling"));
        repository.add(new Magazine(101, "Tech Today", "Tech Publications", 5));

        assertEquals(1, repository.findAll().size());
        assertInstanceOf(Book.class, repository.findById(101));
    }

    @Test
    void testDeleteItem() {
        var repository = createRepository();
        repository.add(new Book(101, "Java Basics", "James Gosling"));

        repository.delete(101);

        assertNull(repository.findById(101));
    }

    @Test
    void testUpdateItem() {
        var repository = createRepository();
        repository.add(new Book(101, "Java Basics", "James Gosling"));

        repository.update(101, new Book(101, "Advanced Java", "James Gosling"));

        assertEquals("Advanced Java", repository.findById(101).getTitle());
    }

    @Test
    void testEmptyRepository() {
        var repository = createRepository();

        assertTrue(repository.findAll().isEmpty());
        assertNull(repository.findById(999));
    }

    @Test
    void testLargeDataset () {
        SetRepository<LibraryItem, Integer> repository =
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
    void testNullInput () {
        SetRepository<LibraryItem, Integer> repository =
                createRepository();

        repository.add(null);

        assertTrue(repository.findAll().isEmpty());
    }


}
