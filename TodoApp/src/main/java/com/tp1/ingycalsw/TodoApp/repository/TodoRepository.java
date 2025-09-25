package com.tp1.ingycalsw.TodoApp.repository;

import com.tp1.ingycalsw.TodoApp.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo,Long> {
}
