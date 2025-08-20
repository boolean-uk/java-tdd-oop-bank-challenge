package com.booleanuk.core.repository;

import com.booleanuk.core.model.BankAccount;
import com.booleanuk.core.model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class BankAccountRepositoryStub implements IBankAccountRepository {
    List<BankAccount> accounts;

    // Constructors
    public BankAccountRepositoryStub() {
        this.accounts = new ArrayList<>();
    }

    // Methods
    @Override
    public void createAccount(BankAccount bankAccount) {
        accounts.add(bankAccount);
    }

    @Override
    public void saveTransaction(int accountId, Transaction transaction) {
        for (BankAccount account : accounts) {
            if (account.getId() == accountId) {
                account.getTransactions().add(transaction);
                return;
            }
        }
        throw new IllegalArgumentException("Account with ID " + accountId + " not found.");
    }

    @Override
    public BankAccount findBankAccountById(int accountId) {
        for (BankAccount account : accounts) {
            if (account.getId() == accountId) {
                return account;
            }
        }
        throw new IllegalArgumentException("Account with ID " + accountId + " not found.");
    }

    @Override
    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
