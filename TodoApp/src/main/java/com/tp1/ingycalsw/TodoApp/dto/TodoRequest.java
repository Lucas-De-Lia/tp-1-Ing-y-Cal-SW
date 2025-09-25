package com.tp1.ingycalsw.TodoApp.dto;

import lombok.Data;

@Data
public class TodoRequest {
    private String title;
    private String description;
    private boolean completed;
}