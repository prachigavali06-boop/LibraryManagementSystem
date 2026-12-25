package com.prachi.librarymanagementsystem.model;

public abstract class LibraryItem {
    private int itemId;
    private String title;
    private boolean available;

    public LibraryItem(int itemId, String title) {
        this.itemId = itemId;
        this.title = title;
        this.available = true;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract void displayDetails();

}