package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Customer {
    private String customerId;
    private Map<String, Account> accounts;

    public Customer(String customerId) {
        this.customerId = customerId;
        this.accounts = new HashMap<>();
    }

    public Account createCurrentAccount(){
        String accountId = UUID.randomUUID().toString();
        CurrentAccount newAccount = new CurrentAccount(accountId, this.customerId);
        this.accounts.put(accountId, newAccount);
        return newAccount;
    }

    public Account createSavingsAccount(){
        String  accountId = UUID.randomUUID().toString();
        SavingsAccount newSavingsAccount = new SavingsAccount(accountId, this.customerId);
        this.accounts.put(accountId, newSavingsAccount);
        return newSavingsAccount;
    }

    public Account getAccount(String accountId){
        return accounts.get(accountId);
    }

    public String getCustomerId() {
        return this.customerId;
    }
    public void setCustomerId(String customerId) {}


    public void addAccount(Account account){
        accounts.put(account.getAccountId(), account);
    }
}
