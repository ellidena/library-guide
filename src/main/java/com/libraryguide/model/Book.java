package com.libraryguide.model;

import java.util.List;

public class Book {
    // -------------------------
    // Basic DB fields
    // -------------------------
    private int id;
    private String title;
    private String description;

    // -------------------------
    // For thymeleaf form binding (IDs only)
    // -------------------------
    /*
    Thymeleaf can only send primitive values, like ints
    not full objects. So the <select> for category
    and the checkboxes for tags bind to these fields

    these are used when INSERTING or UPDATING a book
     */
    private int categoryId;          // <select> binds here
    private List<Integer> tagIds;    // checkboxes bind here

    // -------------------------
    // objects (containing relational data + name)
    // -------------------------
    /*
    These are NOT filled by the form
    They are populated by the RowMapper after fetching from the database

    These are used when DISPLAYING book details in Thymeleaf
     */
    private Category category;       // loaded via RowMapper
    private List<Tag> tags;          // loaded via RowMapper

    public Book() {}

    // getters + setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public List<Integer> getTagIds() {
        return tagIds;
    }

    public void setTagIds(List<Integer> tagIds) {
        this.tagIds = tagIds;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

}
