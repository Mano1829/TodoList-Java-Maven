package com.outbell.test;

import java.time.LocalDate;

public class Todo {

    private int id;
    private String description;
    private LocalDate dueDate;
    private boolean completed;

    // Constructor
    public Todo(int id, String description, LocalDate dueDate) {
        this.id = id;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = false; // Default
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setters (only for completion status)
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // Optional: Overriding toString for easy logging/debugging
    @Override
    public String toString() {
        return "Todo [id=" + id + ", description=" + description + ", dueDate=" + dueDate + ", completed=" + completed + "]";
    }
}