package com.bookKeeping.bookKeeping.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public record ResponseTransactionDTO(
        Integer transaction_id,
        Integer from_account_id,
        Integer to_account_id,
        BigDecimal amount,
        ZonedDateTime transfer_date
) {
}
