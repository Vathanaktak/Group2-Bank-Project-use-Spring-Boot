package org.example.javabankproject.dto.customer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CustomerResponse(
        Long id,
        String username,
        String email,
        String password,
        Double balance
) {
}
