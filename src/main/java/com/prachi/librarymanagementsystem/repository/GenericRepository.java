package com.prachi.librarymanagementsystem.repository;

import java.util.List;

public interface GenericRepository <T, ID>{
    void add(T data);

    T findById(ID id);

    void delete(ID id);

    List<T> findAll();

    void update(ID id, T updatedData);
}
