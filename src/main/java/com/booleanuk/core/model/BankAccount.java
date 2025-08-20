package com.booleanuk.core.model;

import com.booleanuk.core.enums.AccountType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private int id;
    private AccountType accountType;
    private BigDecimal balance; // not used since started working on extension
    private int userId;
    List<Transaction> transactions;

    // Constructors
    public BankAccount(int id, AccountType accountType, BigDecimal balance, int userId) {
        this.id = id;
        this.accountType = accountType;
        this.balance = balance;
        this.userId = userId;
        transactions = new ArrayList<>();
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

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}
