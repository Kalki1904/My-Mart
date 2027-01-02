package com.Mart.demo.model.dto.errorDto;

import org.springframework.http.HttpStatus;

import java.sql.Time;
import java.time.LocalDateTime;

public record ErrorResponse(
        int status,
        String message,
        String error,
        LocalDateTime time
) {
}
