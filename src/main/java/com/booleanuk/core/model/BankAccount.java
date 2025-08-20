package com.booleanuk.core.model;

import com.booleanuk.core.enums.AccountType;

import java.math.BigDecimal;

public class BankAccount {
    private int id;
    private AccountType accountType;
    private BigDecimal balance;
    private int userId;

    // Constructors
    public BankAccount(int id, AccountType accountType, BigDecimal balance, int userId) {
        this.id = id;
        this.accountType = accountType;
        this.balance = balance;
        this.userId = userId;
    }

    // Getters & setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
