package com.arstialmq.todolist.mapper;

import com.arstialmq.todolist.dto.request.TodoRequest;
import com.arstialmq.todolist.dto.response.TodoResponse;
import com.arstialmq.todolist.entity.ToDo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TodoMapper {
    ToDo toToDo(TodoRequest request);
    TodoResponse toTodoResponse(ToDo toDo);
    void updateTodo(TodoRequest request, @MappingTarget ToDo todo);
}
