package com.booleanuk.core.repository;

import com.booleanuk.core.model.BankAccount;
import com.booleanuk.core.model.Transaction;

public interface IBankAccountRepository {
    void createAccount(BankAccount bankAccount);
    void saveTransaction(Transaction transaction);
    BankAccount findBankAccountById(int accountId);
}
