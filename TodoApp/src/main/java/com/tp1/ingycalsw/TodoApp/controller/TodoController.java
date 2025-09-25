package com.tp1.ingycalsw.TodoApp.controller;

import com.tp1.ingycalsw.TodoApp.dto.TodoRequest;
import com.tp1.ingycalsw.TodoApp.dto.TodoResponse;
import com.tp1.ingycalsw.TodoApp.model.Todo;
import com.tp1.ingycalsw.TodoApp.service.TodoService;
import com.tp1.ingycalsw.TodoApp.util.TodoMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService service;
    private final TodoMapper mapper;

    public TodoController( TodoService service, TodoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<TodoResponse> getAll() {
        //HOT FIX EXAMPLE

        // New feature 1
        // New feature B to be deleted

        return service.getAllTodos()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    //Get(param id: Long)
    @GetMapping("/{id}")
    public TodoResponse getById(@PathVariable Long id) {
        Todo todo = service.getTodoById(id);
        return mapper.toResponse(todo);
    }

    //Post(request: TodoRequest)
    @PostMapping
    public TodoResponse create(@RequestBody TodoRequest request) {
        Todo todo = mapper.toEntity(request);
        Todo saved = service.createTodo(todo);
        return mapper.toResponse(saved);
    }

    //Put(param: id:Long ,request: TodoRequest)
    @PutMapping("/{id}")
    public TodoResponse update(@PathVariable Long id, @RequestBody TodoRequest request) {
        Todo todo = mapper.toEntity(request);
        Todo updated = service.updateTodo(id, todo);
        return mapper.toResponse(updated);
    }

    //Delete(param: id:Long)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteTodo(id);
    }
}