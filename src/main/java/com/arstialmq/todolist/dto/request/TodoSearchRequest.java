package com.arstialmq.todolist.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TodoSearchRequest {
    UUID owner;

    String keyword;
    Boolean completed;
    @Builder.Default
    Integer page = 0;
    @Builder.Default
    Integer size = 10;

    @Builder.Default
    String sortBy = "createdAt";

    @Builder.Default
    String direction = "desc";
}
