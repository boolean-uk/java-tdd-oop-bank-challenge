package com.booleanuk.core;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private final String accountId;
    private final String customerId;
    private float balance;
    private final List<Transaction> transactions;

    public Account(String accountId, String customerId, float balance) {
        this.accountId = accountId;
        this.customerId = customerId;
        this.balance = balance;
        this.transactions = new ArrayList<>();

    }

    public void deposit(float amount) {
        if (amount <= 0.0f) {
            throw new IllegalArgumentException("deposit amount must be positive");
        }
        this.balance += amount;

        this.transactions.add(new Transaction(
                this.accountId, LocalDate.now(), amount,"CREDIT", this.balance
        ));
    }

    public void withdraw(float amount) {
        if (amount <= 0.0f) {
            throw new IllegalArgumentException("deposit amount must be positive");
        }
        this.balance -= amount;
        this.transactions.add(new Transaction(
                this.accountId,
                LocalDate.now(),
                amount,
                "DEBIT",
                this.balance
        ));
    }

    public String generateStatement() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        List<Transaction> transactions = new ArrayList<>(this.getTransactions());
        transactions.sort((a, b) -> b.getDate().compareTo(a.getDate()));

        StringBuilder sb = new StringBuilder();
        sb.append("date       || credit  || debit  || balance");

        for (int i = 0; i < transactions.size(); i++) {
            Transaction trans = transactions.get(i);
            String date = trans.getDate().format(dtf);
            String credit = "CREDIT".equals(trans.getType()) ? String.format("%.2f", trans.getAmount()) : "       ";
            String debit = "DEBIT".equals(trans.getType()) ? String.format("%.2f", trans.getAmount()) : "      ";
            String balance = String.format("%.2f", trans.getBalanceAtTime());


            sb.append("\n")
                    .append(date).append(" || ")
                    .append(credit).append(" || ")
                    .append(debit).append(" || ")
                    .append(balance);
        }

        return sb.toString();

    }


    public float getBalance() {
        return this.balance;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }


    public List<Transaction> getTransactions() {
        return this.transactions;
    }

}