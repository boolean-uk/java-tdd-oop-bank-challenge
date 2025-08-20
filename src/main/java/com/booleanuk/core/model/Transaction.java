package com.booleanuk.core.model;

import com.booleanuk.core.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private int id;
    private BigDecimal amount;
    private TransactionType transactionType;
    private LocalDate date;

    // Constructors
    public Transaction(int id, BigDecimal amount, TransactionType transactionType, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDateTime(LocalDate date) {
        this.date = date;
    }
}
