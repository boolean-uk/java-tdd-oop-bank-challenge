package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {

    @Test
    public void testCreateCurrentAccount() {
        Customer customer = new Customer("A1-Idd");

        Account account = customer.createCurrentAccount();


        Assertions.assertEquals(account, customer.getAccount(account.getAccountId()));
        Assertions.assertNotNull(account);

    }

    @Test
    public void testCreateSavingsAccount() {
        Customer customer = new Customer("B1-Idd");
        Account account = customer.createSavingsAccount();

        Assertions.assertEquals(account, customer.getAccount(account.getAccountId()));
        Assertions.assertNotNull(account);
    }

    @Test
    public void testAddAccount() {
        Customer customer = new Customer("C-123");
        Account account = new CurrentAccount("ACC-001", "C-123");

        customer.addAccount(account);

        Assertions.assertEquals(account, customer.getAccount("ACC-001"));
    }

    @Test
    public void testGetAccountReturnsNullWhenMissing() {
        Customer customer = new Customer("C-404");
        Assertions.assertEquals(null, customer.getAccount("does-not-exist"));
    }

    @Test
    public void testCreatedAccountsHaveDifferentIds() {
        Customer customer = new Customer("C-uniq");

        Account a1 = customer.createCurrentAccount();
        Account a2 = customer.createSavingsAccount();

        Assertions.assertEquals(false, a1.getAccountId().equals(a2.getAccountId()));
    }


}
