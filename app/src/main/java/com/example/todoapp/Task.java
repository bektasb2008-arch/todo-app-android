package com.example.todoapp;

import java.io.Serializable;

/**
 * Модель данных для задачи
 */
public class Task implements Serializable {
    private int id;
    private String title;
    private String description;
    private long createdDate;
    private boolean isCompleted;

    public Task() {
    }

    public Task(String title) {
        this.title = title;
        this.createdDate = System.currentTimeMillis();
        this.isCompleted = false;
    }

    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.createdDate = System.currentTimeMillis();
        this.isCompleted = false;
    }

    public Task(int id, String title, String description, long createdDate, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdDate = createdDate;
        this.isCompleted = isCompleted;
    }

    // Getters and Setters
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

    public long getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(long createdDate) {
        this.createdDate = createdDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", createdDate=" + createdDate +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
