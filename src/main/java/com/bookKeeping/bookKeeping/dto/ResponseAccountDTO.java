package com.bookKeeping.bookKeeping.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public record ResponseAccountDTO(Integer account_id,
                                 String name,
                                 BigDecimal balance,
                                 ZonedDateTime created_at) {
}
