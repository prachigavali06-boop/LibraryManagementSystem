package com.prachi.librarymanagementsystem.interfaces;

public interface Borrowable {
    void issueItem();
    void returnItem();
    boolean isAvailable();
}
