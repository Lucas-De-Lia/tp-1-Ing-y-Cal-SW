package com.tp1.ingycalsw.TodoApp.util;

import com.tp1.ingycalsw.TodoApp.dto.TodoRequest;
import com.tp1.ingycalsw.TodoApp.dto.TodoResponse;
import com.tp1.ingycalsw.TodoApp.model.Todo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TodoMapper {
    TodoMapper INSTANCE = Mappers.getMapper(TodoMapper.class);

    Todo toEntity( TodoRequest request);

    @Mapping(target = "id", source = "id")
    TodoResponse toResponse( Todo todo);
}
