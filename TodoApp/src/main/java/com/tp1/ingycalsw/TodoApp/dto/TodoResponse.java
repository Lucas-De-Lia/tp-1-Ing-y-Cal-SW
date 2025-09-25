package com.tp1.ingycalsw.TodoApp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TodoResponse {
    private Long id;
    private String title;
    private String description;
    private boolean completed;
}