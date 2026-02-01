package com.banking.app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionDto(
    Long transactionId,
    Long accountId,
    String transactionType,
    BigDecimal amount,
    String description,
    BigDecimal balanceAfter,
    LocalDateTime transactionDate,
    String status,
    String referenceId
) {
}

