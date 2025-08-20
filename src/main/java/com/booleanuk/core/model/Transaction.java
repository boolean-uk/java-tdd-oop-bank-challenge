package com.booleanuk.core.model;

import com.booleanuk.core.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private int id;
    private TransactionType transactionType;
    private BigDecimal amount;
    private LocalDate date;

    // Constructors
    public Transaction(int id, TransactionType transactionType, BigDecimal amount, LocalDate date) {
        this.id = id;
        this.transactionType = transactionType;
        this.amount = amount;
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
