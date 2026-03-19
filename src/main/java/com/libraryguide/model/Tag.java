package com.libraryguide.model;

public class Tag {
    private int id;
    private String name;

    public Tag() {}

    public Tag(int id, String name) {
        // maps to tag.tag_id
        this.id = id;

        // maps to tag.name
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
