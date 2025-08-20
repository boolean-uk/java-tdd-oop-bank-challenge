package com.booleanuk.core.dto;

import com.booleanuk.core.enums.AccountType;
import com.booleanuk.core.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequestDto(int accountId, BigDecimal amount, TransactionType transactionType, LocalDate date) {
}
