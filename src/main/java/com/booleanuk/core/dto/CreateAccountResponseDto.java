package com.booleanuk.core.dto;

public record CreateAccountResponseDto(boolean success, String message, int accountId, int userId, String accountType) {
}
