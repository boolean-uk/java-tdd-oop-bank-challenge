package com.booleanuk.core.model;

import java.math.BigDecimal;

public class OverdraftRequest {
    private int overdraftId;
    private int accountId;
    private BigDecimal amount;

    public OverdraftRequest(int overdraftId, int accountId, BigDecimal amount) {
        this.overdraftId = overdraftId;
        this.accountId = accountId;
        this.amount = amount;
    }

    public int getOverdraftId() {
        return overdraftId;
    }

    public void setOverdraftId(int overdraftId) {
        this.overdraftId = overdraftId;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
