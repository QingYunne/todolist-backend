package com.arstialmq.todolist.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    VALIDATION_ERROR(1001, "Validation failed"),

    TODO_NOT_FOUND(1002, "Todo not found"),

    OWNER_INVALID(1003, "Owner is invalid"),

    INTERNAL_SERVER_ERROR(9999, "Internal server error");

    private int code;
    private String message;
}
