
package com.prachi.librarymanagementsystem.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class MapRepository<T, ID> implements GenericRepository<T, ID> {

    private final Map<ID, T> data = new HashMap<>();

    private final Function<T, ID> idExtractor;

    public MapRepository(Function<T, ID> idExtractor) {
        this.idExtractor = idExtractor;
    }

    // Add item
    @Override
    public void add(T item) {

        if (item == null) {
            System.out.println("Invalid item details.");
            return;
        }

        ID id = idExtractor.apply(item);

        if (id == null) {
            System.out.println("Invalid item ID.");
            return;
        }

        if (data.containsKey(id)) {
            System.out.println("Duplicate item ID.");
            return;
        }

        data.put(id, item);
        System.out.println("Item added successfully.");
    }

    @Override
    public T findById(ID id) {

        if (id == null) {
            return null;
        }

        return data.get(id);
    }

    // Delete item
    @Override
    public void delete(ID id) {

        if (id == null || !data.containsKey(id)) {
            System.out.println("Item does not exist.");
            return;
        }

        data.remove(id);
        System.out.println("Item deleted successfully.");
    }

    // Display all items
    @Override
    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    // Update item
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

        if (!data.containsKey(id)) {
            System.out.println("Item does not exist.");
            return;
        }

        data.put(id, updatedItem);
        System.out.println("Item updated successfully.");
    }
}
