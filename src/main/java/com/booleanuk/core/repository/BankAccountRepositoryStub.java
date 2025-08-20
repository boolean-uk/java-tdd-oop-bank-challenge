package com.booleanuk.core.repository;

import com.booleanuk.core.model.BankAccount;
import com.booleanuk.core.model.Transaction;

public class BankAccountRepositoryStub implements IBankAccountRepository {
    @Override
    public void createAccount(BankAccount bankAccount) {

    }

    @Override
    public void saveTransaction(Transaction transaction) {

    }

    @Override
    public BankAccount findBankAccountById(int accountId) {
        return null;
    }
}
