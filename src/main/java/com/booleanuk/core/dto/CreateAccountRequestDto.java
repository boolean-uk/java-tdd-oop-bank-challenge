package com.booleanuk.core.dto;

import com.booleanuk.core.enums.AccountType;

public record CreateAccountRequestDto(int userId, AccountType accountType) {
}
