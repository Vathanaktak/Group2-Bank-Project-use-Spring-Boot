package org.example.javabankproject.dto.customer;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ErrorResponse<T>(
        String message,
        LocalDateTime timeStamp,
        Integer status,
        T error
) {
}
