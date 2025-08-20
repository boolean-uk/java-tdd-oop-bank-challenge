package com.booleanuk.core.repository;

import com.booleanuk.core.model.BankAccount;
import com.booleanuk.core.model.OverdraftRequest;
import com.booleanuk.core.model.Transaction;

import java.util.List;

public interface IBankAccountRepository {
    void createAccount(BankAccount bankAccount);
    void saveTransaction(int accountId, Transaction transaction);
    BankAccount findBankAccountById(int accountId);
    List<BankAccount> getAccounts();
    List<OverdraftRequest> getOverdraftRequests();
    OverdraftRequest getOverdraftRequestById(int overdraftId);
    void addOverdraftRequest(OverdraftRequest overdraftRequest);
}
