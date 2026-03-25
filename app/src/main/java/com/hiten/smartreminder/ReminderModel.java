package com.hiten.smartreminder;

public class ReminderModel {
    private int id;
    private String title;
    private String description;
    private String time;
    private String location;
    private String category;
    private String priority; // New UPS Feature: Priority-driven tasks

    public ReminderModel(int id, String title, String description, String time, String location, String category, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.time = time;
        this.location = location;
        this.category = category;
        this.priority = priority;
    }

    public ReminderModel(String title, String description, String time, String location, String category, String priority) {
        this.title = title;
        this.description = description;
        this.time = time;
        this.location = location;
        this.category = category;
        this.priority = priority;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}
