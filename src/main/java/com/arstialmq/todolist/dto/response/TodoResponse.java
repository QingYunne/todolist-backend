package com.arstialmq.todolist.dto.response;

import com.arstialmq.todolist.entity.Time;
import jakarta.persistence.Embedded;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class TodoResponseDTO {
    private Long id;

    private String tittle;
    private String description;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
