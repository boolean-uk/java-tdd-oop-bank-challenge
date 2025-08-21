package com.booleanuk.core;

import java.time.LocalDate;

public class Transaction {
    private String accountId;
    private LocalDate date;
    private float amount;
    private String type;
    private float balanceAtTime;

    public Transaction(String accountId, LocalDate date, float amount, String type, float balanceAtTime) {
        this.accountId = accountId;
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.balanceAtTime = balanceAtTime;
    }

    public LocalDate getDate() {
        return date;
    }

    public float getBalanceAtTime() {
        return balanceAtTime;
    }

    public String getType() {
        return type;
    }

    public float getAmount() {
        return amount;
    }

    public String getAccountId() {
        return accountId;
    }
}
