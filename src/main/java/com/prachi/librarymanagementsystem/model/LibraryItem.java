
package com.prachi.librarymanagementsystem.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "item_type",
        discriminatorType = DiscriminatorType.STRING
)
public abstract class LibraryItem {

    @Id
    private int itemId;

    private String title;
    private boolean available;

    // Required by Hibernate
    protected LibraryItem() {
    }

    public LibraryItem(int itemId, String title) {
        this.itemId = itemId;
        this.title = title;
        this.available = true;
    }

    public int getItemId() {
        return itemId;
    }

    @JsonProperty("itemId")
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
