package com.example.planningapp;

public class Task {
    private int id;
    private String title;
    private String date;

    // Constructor
    public Task(int id, String title, String date) {
        this.id = id;
        this.title = title;
        this.date = date;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }
}