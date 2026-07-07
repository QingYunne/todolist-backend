package com.arstialmq.todolist.exception;

import com.arstialmq.todolist.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.AbstractMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<List<ValidationError>>> handleValidationException(MethodArgumentNotValidException exception) {
        return handleValidation(
                exception.getBindingResult().getFieldErrors().stream(),
                fieldError -> ValidationError.builder()
                        .field(fieldError.getField())
                        .message(fieldError.getDefaultMessage())
                        .build()
        );
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ApiResponse<List<ValidationError>>> handleHandlerMethodValidation(
            HandlerMethodValidationException ex) {

        return handleValidation(
                ex.getParameterValidationResults()
                        .stream()
                        .flatMap(result ->
                                result.getResolvableErrors().stream()
                                        .map(error -> new AbstractMap.SimpleEntry<>(result, error))),
                entry -> {
                    MessageSourceResolvable error = entry.getValue();
                    String field = (error instanceof FieldError fieldError)
                            ? fieldError.getField()
                            : entry.getKey().getMethodParameter().getParameterName();

                    return ValidationError.builder()
                            .field(field)
                            .message(error.getDefaultMessage())
                            .build();
                }
        );
    }

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException exception) {
        ErrorCode errorCode = exception.getErrorCode();
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .build();

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception exception) {
        log.error("Unexpected exception", exception);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(ErrorCode.INTERNAL_SERVER_ERROR.getCode())
                .message(ErrorCode.INTERNAL_SERVER_ERROR.getMessage())
                .build();
        return ResponseEntity.internalServerError().body(response);
    }

    private <T> ResponseEntity<ApiResponse<List<ValidationError>>> handleValidation(
            Stream<T> stream,
            Function<T, ValidationError> mapper) {

        List<ValidationError> errors = stream
                .map(mapper)
                .toList();

        ApiResponse<List<ValidationError>> response =
                ApiResponse.<List<ValidationError>>builder()
                        .code(ErrorCode.VALIDATION_ERROR.getCode())
                        .message(ErrorCode.VALIDATION_ERROR.getMessage())
                        .result(errors)
                        .build();

        return ResponseEntity.badRequest().body(response);
    }
}
