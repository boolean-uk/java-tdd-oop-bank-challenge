package com.booleanuk.core.dto;

import java.math.BigDecimal;

public record ReviewOverdraftResponseDto(boolean approved, String message, int accountId, BigDecimal amount) {
}
