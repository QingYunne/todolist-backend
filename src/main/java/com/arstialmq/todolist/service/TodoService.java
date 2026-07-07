package com.arstialmq.todolist.service;

import com.arstialmq.todolist.dto.request.TodoRequest;
import com.arstialmq.todolist.dto.request.TodoSearchRequest;
import com.arstialmq.todolist.dto.response.ApiResponse;
import com.arstialmq.todolist.dto.response.PageResponse;
import com.arstialmq.todolist.dto.response.TodoResponse;
import com.arstialmq.todolist.entity.ToDo;
import com.arstialmq.todolist.exception.AppException;
import com.arstialmq.todolist.exception.ErrorCode;
import com.arstialmq.todolist.mapper.TodoMapper;
import com.arstialmq.todolist.repository.ToDoRepository;
import com.arstialmq.todolist.specification.TodoSpecificationBuilder;
import com.arstialmq.todolist.utils.JPACustomUtil;
import com.arstialmq.todolist.utils.PageUtil;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TodoService {

    ToDoRepository repository;
    TodoMapper mapper;

    public TodoResponse create(UUID owner, TodoRequest request) {
        ToDo todo = mapper.toToDo(request);

//        System.out.println(todo.getTitle());
//        System.out.println(todo.getDescription());
        todo.setOwner(owner);
        todo.setCompleted(false);
        System.out.println(todo.getCompleted()); // phải là false

        ToDo todoResponse = repository.save(todo);

        System.out.println(todoResponse.getCompleted()); // cũng phải là false

        System.out.println(todoResponse.getDescription());
        return mapper.toTodoResponse(todoResponse);
    }

    public TodoResponse update(Long id, UUID owner, TodoRequest request) {
        ToDo foundTodo = repository.findByIdAndOwner(id, owner).orElseThrow(()-> new AppException(ErrorCode.TODO_NOT_FOUND));
        mapper.updateTodo(request, foundTodo);
        ToDo updatedTodo = repository.save(foundTodo);
        return mapper.toTodoResponse(updatedTodo);
    }

    public void delete(Long id, UUID owner) {
        ToDo todo = repository.findById(id).orElseThrow(()-> new AppException(ErrorCode.TODO_NOT_FOUND));
        repository.delete(todo);
    }

    public PageResponse<TodoResponse> getTodos(TodoSearchRequest request, UUID owner) {
        if (owner == null) {
            throw new AppException(ErrorCode.OWNER_INVALID);
        }
        Page<TodoResponse> page = repository.findAll(
            TodoSpecificationBuilder.build(request, owner),
                JPACustomUtil.build(request.getDirection(), request.getSortBy(), request.getPage(), request.getSize())
        )
                .map(mapper::toTodoResponse);
        return PageUtil.of(page);
    }
}
