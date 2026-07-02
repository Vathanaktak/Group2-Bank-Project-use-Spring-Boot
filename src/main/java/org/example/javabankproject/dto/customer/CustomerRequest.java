package org.example.javabankproject.dto.customer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CustomerRequest(
        @NotNull(message = "username must be require")
         String username,
         @NotBlank(message = "email must be require")
         String email,
         @NotBlank(message = "password must be require")
         String password,
         @NotNull(message = "balance must be require")
         @Positive(message = "balance can not negative")
         Double balance
) {
}
