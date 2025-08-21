package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class AccountTest {

    @Test
    public void testDepositForCurrentAccount() {
        Account account = new CurrentAccount("ACC-001", "C-123");
        float initialBalance = account.getBalance();
        float depositAmount = 500.0f;

        account.deposit(depositAmount);

        Assertions.assertEquals(initialBalance + depositAmount, account.getBalance());

    }
    @Test
    public void testDepositForSavingAccount() {
        Account account = new CurrentAccount("ACC-001", "C-123");
        float initialBalance = account.getBalance();
        float depositAmount = 400.0f;
        account.deposit(depositAmount);

        Assertions.assertEquals(initialBalance + depositAmount, account.getBalance());
    }


    @Test
    public void testMultipleDepositsBalance() {
        Account account = new CurrentAccount("ACC-001", "C-123");

        account.deposit(1000f);
        account.deposit(2000f);

        Assertions.assertEquals(3000f, account.getBalance());
        Assertions.assertEquals(2, account.getTransactions().size());
    }

    @Test
    public void testWithdrawForCurrentAccount() {
        Account account = new CurrentAccount("ACC-001", "C-123");

        account.deposit(500.0f);
        float startingBalance = account.getBalance();

        float withdrawAmount = 200.0f;
        account.withdraw(withdrawAmount);

        Assertions.assertEquals(startingBalance - withdrawAmount, account.getBalance());

    }

    @Test
    public void testMultipleWithdrawals() {
        Account account = new CurrentAccount("ACC-001", "C-123");
        account.deposit(1000f);

        account.withdraw(100f);
        account.withdraw(200f);

        Assertions.assertEquals(700f, account.getBalance(), 0.0001f);
        Assertions.assertEquals(3, account.getTransactions().size());

        Transaction last = account.getTransactions().get(2);
        Assertions.assertEquals("DEBIT", last.getType());
        Assertions.assertEquals(200f, last.getAmount(), 0.0001f);
    }

    @Test
    public void testAddTransactionStoresTransaction() {
        Account account = new CurrentAccount("ACC-100", "C-123");

        Transaction tx = new Transaction("ACC-100", LocalDate.now(), 500, "CREDIT", 500);
        account.addTransaction(tx);

        Assertions.assertEquals(1, account.getTransactions().size());
        Assertions.assertEquals(tx, account.getTransactions().get(0));
    }

    @Test
    public void testGetTransactionsInitiallyEmpty() {
        Account account = new CurrentAccount("ACC-101", "C-123");

        Assertions.assertNotNull(account.getTransactions());
        Assertions.assertTrue(account.getTransactions().isEmpty());

    }

    @Test
    public void testGenerateStatementContainsHeader() {
        Account account = new CurrentAccount("ACC-102", "C-123");

        account.addTransaction(new Transaction("ACC-102", LocalDate.of(2012, 1, 10), 1000f, "CREDIT", 1000f));
        account.addTransaction(new Transaction("ACC-102", LocalDate.of(2012, 1, 13), 2000f, "CREDIT", 3000f));
        account.addTransaction(new Transaction("ACC-102", LocalDate.of(2012, 1, 14), 500f, "DEBIT", 2500f));

        String statement = account.generateStatement();

        Assertions.assertTrue(statement.contains("date       || credit  || debit  || balance"));
        Assertions.assertTrue(statement.contains("14/01/2012"));
        Assertions.assertTrue(statement.contains("13/01/2012"));
        Assertions.assertTrue(statement.contains("10/01/2012"));
    }

    @Test
    public void testStatementMatchesAcceptanceCriteriaExact() {
        Account account = new CurrentAccount("ACC-023", "C-1");

        account.addTransaction(new Transaction("ACC-023", java.time.LocalDate.of(2012, 1, 10), 1000.0f, "CREDIT", 1000.0f));
        account.addTransaction(new Transaction("ACC-023", java.time.LocalDate.of(2012, 1, 13), 2000.0f, "CREDIT", 3000.0f));
        account.addTransaction(new Transaction("ACC-023", java.time.LocalDate.of(2012, 1, 14), 500.0f,  "DEBIT",  2500.0f));

        String expected = String.join("\n",
                "date       || credit  || debit  || balance",
                "14/01/2012 ||         || 500.00 || 2500.00",
                "13/01/2012 || 2000.00 ||        || 3000.00",
                "10/01/2012 || 1000.00 ||        || 1000.00"
        );

        Assertions.assertEquals(expected, account.generateStatement());
    }



}
