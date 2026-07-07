package com.arstialmq.todolist.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PageResponse<T> {

    List<T> items;
    int page;
    long totalElements;
    int totalPages;
    private boolean first;
    private boolean last;
}
