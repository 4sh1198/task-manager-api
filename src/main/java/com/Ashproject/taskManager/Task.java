package com.Ashproject.taskManager;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    private boolean completed;

    private LocalDateTime created;

    @Future(message = "Deadline must be in the future")
    private LocalDateTime deadline;

    //getters
    public int getId() {
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public boolean isCompleted() {
        return completed;
    }
    public LocalDateTime getCreated() {
        return created;
    }
    public LocalDateTime getDeadline() {
        return deadline;
    }

    //setters
    public void setId(int id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    @PrePersist
    protected void onCreate() {
        this.created = LocalDateTime.now();
    }
    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    protected Task(){}

    //constructor
    public Task(int id, String title, String description, boolean completed, LocalDateTime deadline){
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.deadline = deadline;
    }

    //constructor for tests
    public Task(String title, String description, boolean completed, LocalDateTime deadline) {
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.deadline = deadline;
    }
}