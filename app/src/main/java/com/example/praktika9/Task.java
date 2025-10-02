package com.example.praktika9;



public class Task {
    private int id;
    private String title;
    private String deadline;
    private String category;
    private boolean isCompleted;

    // Конструктор
    public Task(int id, String title, String deadline, String category, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.category = category;
        this.isCompleted = isCompleted;
    }

    // Геттеры и сеттеры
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

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }
}
