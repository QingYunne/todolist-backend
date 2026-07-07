package com.arstialmq.todolist.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.awt.print.Pageable;

public final class JPACustomUtil {
    private JPACustomUtil() {}

    public static PageRequest build(String direction, String sortBy, int page, int size) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return PageRequest.of(
                page,
                size,
                sort
        );
    }
}
