package com.arstialmq.todolist.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TodoResponse {

    Long id;
    String title;
    String description;
    Boolean completed;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    LocalDateTime updatedAt;
}
