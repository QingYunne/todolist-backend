package com.arstialmq.todolist.controller;

import com.arstialmq.todolist.dto.request.TodoRequest;
import com.arstialmq.todolist.dto.request.TodoSearchRequest;
import com.arstialmq.todolist.dto.response.ApiResponse;
import com.arstialmq.todolist.dto.response.PageResponse;
import com.arstialmq.todolist.dto.response.SuccessCode;
import com.arstialmq.todolist.dto.response.TodoResponse;
import com.arstialmq.todolist.service.TodoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TodoController {

    TodoService todoService;

    @PostMapping("")
    public ResponseEntity<ApiResponse<TodoResponse>> create(@RequestHeader("X-Owner-Id") @NotNull UUID owner, @RequestBody @Valid TodoRequest request) {
        return ResponseEntity.ok().body(ApiResponse.success(
                "Todo created successfully",
                todoService.create(owner, request)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<TodoResponse>> update(@PathVariable @NotNull Long id, @RequestHeader("X-Owner-Id") @NotNull UUID owner, @RequestBody @Valid TodoRequest request) {
        return ResponseEntity.ok().body(ApiResponse.success(
                "Todo updated successfully",
                todoService.update(id, owner, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NotNull Long id, @RequestHeader("X-Owner-Id") @NotNull UUID owner) {
        todoService.delete(id, owner);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse<PageResponse<TodoResponse>>> list(@Valid @ModelAttribute TodoSearchRequest request,  @RequestHeader("X-Owner-Id") UUID owner) {
        return ResponseEntity.ok().body(ApiResponse.success(
                "Todos retrieved successfully",
                todoService.getTodos(request, owner)));
    }
}
