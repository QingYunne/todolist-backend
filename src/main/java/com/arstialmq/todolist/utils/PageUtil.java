package com.arstialmq.todolist.utils;

import com.arstialmq.todolist.dto.response.PageResponse;
import org.springframework.data.domain.Page;

public final class PageUtil {
    public static <T> PageResponse<T> of(Page<T> page){

        return PageResponse.<T>builder()
                .items(page.getContent())
                .page(page.getNumber())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .build();
    }
}
