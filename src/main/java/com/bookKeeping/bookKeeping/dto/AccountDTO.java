package com.bookKeeping.bookKeeping.dto;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record AccountDTO( @NotNull
                          @Pattern(regexp = "^[A-Za-z ]+$", message = "Only letters and spaces are allowed")
                          String name,
                         @NotNull
                         @Positive(message = "amount must be > 0")
                          BigDecimal balance) {
}
