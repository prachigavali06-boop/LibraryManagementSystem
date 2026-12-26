
package com.prachi.librarymanagementsystem.repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class SortedListRepository<T, ID>
        implements GenericRepository<T, ID> {

    private final List<T> data = new ArrayList<>();
    private final Function<T, ID> idExtractor;
    private final Comparator<T> comparator;

    public SortedListRepository(
            Function<T, ID> idExtractor,
            Comparator<T> comparator) {
        this.idExtractor = idExtractor;
        this.comparator = comparator;
    }

    @Override
    public void add(T item) {
        if (item == null) {
            System.out.println("Invalid item details.");
            return;
        }

        ID id = idExtractor.apply(item);

        if (id == null || findById(id) != null) {
            System.out.println("Invalid or duplicate item ID.");
            return;
        }

        data.add(item);
        data.sort(comparator);

        System.out.println("Item added successfully.");
    }

    @Override
    public T findById(ID id) {
        if (id == null) return null;

        for (T item : data) {
            if (id.equals(idExtractor.apply(item))) {
                return item;
            }
        }

        return null;
    }

    @Override
    public void delete(ID id) {
        T item = findById(id);

        if (item == null) {
            System.out.println("Item does not exist.");
            return;
        }

        data.remove(item);
        System.out.println("Item deleted successfully.");
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(data);
    }

    @Override
    public void update(ID id, T updatedItem) {
        if (id == null || updatedItem == null) {
            System.out.println("Invalid item details.");
            return;
        }

        ID updatedId = idExtractor.apply(updatedItem);

        if (!id.equals(updatedId)) {
            System.out.println("Item ID mismatch.");
            return;
        }

        T existingItem = findById(id);

        if (existingItem == null) {
            System.out.println("Item does not exist.");
            return;
        }

        data.remove(existingItem);
        data.add(updatedItem);
        data.sort(comparator);

        System.out.println("Item updated successfully.");
    }
}
