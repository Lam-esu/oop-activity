package com.secureapp.model;

public class Record {
    private int id;
    private String title;
    private String description;
    private String category;
    private int createdBy;

    public Record(int id, String title, String description, String category, int createdBy) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.createdBy = createdBy;
    }

    public Record(String title, String description, String category, int createdBy) {
        this(0, title, description, category, createdBy);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getCreatedBy() { return createdBy; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(String category) { this.category = category; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
}
