package org.example.javabankproject.dto.transaction;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TransactionRequest(
        String username,
        String uuid,
        String status,
        String data,
        Double amount
) {
}

