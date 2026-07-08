package org.example.javabankproject.dto.transaction;

import lombok.Builder;
import org.example.javabankproject.entity.transaction.Type;

import java.time.LocalDateTime;

@Builder
public record TransactionResponse(
        String username,
        String uuid,
        String status,
        String data,
        Double amount
) {
}
