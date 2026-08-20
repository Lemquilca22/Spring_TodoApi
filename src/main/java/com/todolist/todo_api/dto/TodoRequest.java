package com.todolist.todo_api.dto;

import jakarta.validation.constraints.NotBlank;

public class TodoRequest {

    @NotBlank(message = "El título es obligatorio")
    private String title;

    private String description;

    public TodoRequest() {}

    public TodoRequest(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}