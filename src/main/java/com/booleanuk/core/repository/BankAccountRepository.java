package com.booleanuk.core.repository;

import com.booleanuk.core.model.BankAccount;
import com.booleanuk.core.model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class BankAccountRepository implements IBankAccountRepository {
    List<BankAccount> accounts;

    // Constructors
    public BankAccountRepository() {
        this.accounts = new ArrayList<>();
    }

    // Methods
    @Override
    public void createAccount(BankAccount bankAccount) {

    }

    @Override
    public void saveTransaction(int accountId, Transaction transaction) {

    }

    @Override
    public BankAccount findBankAccountById(int accountId) {
        return null;
    }

    @Override
    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
