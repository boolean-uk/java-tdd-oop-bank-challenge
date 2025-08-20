package com.booleanuk.core.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionResponseDto(boolean success, String message, int accountId, String accountType, String transactionType, BigDecimal amount, LocalDate date, boolean overdraftRequest) {
}
