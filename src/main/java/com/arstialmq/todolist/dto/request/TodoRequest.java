package com.arstialmq.todolist.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;

public class TodoRequestDTO {

    private UUID owner;
    private String tittle;
    private String description;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
