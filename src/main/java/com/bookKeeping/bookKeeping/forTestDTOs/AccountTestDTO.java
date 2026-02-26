package com.bookKeeping.bookKeeping.forTestDTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record AccountTestDTO(
        @NotNull
        @Pattern(regexp = "^[A-Za-z ]+$", message = "Only letters and spaces are allowed")
        String name,
        @NotNull

        String balance
) {
}
