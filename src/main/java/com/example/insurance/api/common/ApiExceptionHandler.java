package com.example.insurance.api.common;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleIllegalArgument(IllegalArgumentException exception) {
        return new ErrorResponse(
                "BAD_REQUEST",
                exception.getMessage(),
                OffsetDateTime.now()
        );
    }

    public record ErrorResponse(
            String code,
            String message,
            OffsetDateTime timestamp
    ) {}
}
