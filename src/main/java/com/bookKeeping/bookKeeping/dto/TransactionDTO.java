package com.bookKeeping.bookKeeping.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransactionDTO(
        @NotNull
        @Positive(message = "Amount must be a positive whole number")
        Integer from_account_id,
        @NotNull
        @Positive(message = "Amount must be a positive whole number")
        Integer to_account_id,
        @NotNull
        @Positive(message = "amount must be > 0")
        BigDecimal amount
) {
}
