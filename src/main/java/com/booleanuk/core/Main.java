package com.booleanuk.core;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // Create a customer
        Customer customer = new Customer("C-001");
        System.out.println("Customer ID: " + customer.getCustomerId());
        // Create accounts via methods
        Account current = customer.createCurrentAccount();
        Account savings = customer.createSavingsAccount();

        System.out.println("Created Current Account ID: " + current.getAccountId());
        System.out.println("Created Savings Account ID: " + savings.getAccountId());

        Account foundCurrent = customer.getAccount(current.getAccountId());
        Account foundSavings = customer.getAccount(savings.getAccountId());

        System.out.println("Found Current equals created? " + (foundCurrent == current));
        System.out.println("Found Savings equals created? " + (foundSavings == savings));

        Account external = new CurrentAccount("ACC-001", "C-001");
        customer.addAccount(external);
        System.out.println("Added external account with ID: " + external.getAccountId());
        System.out.println("Lookup external: " + (customer.getAccount("ACC-001") == external));

        Account account = new CurrentAccount("ACC-023", "C-1");

        // Add the three example transactions
        account.addTransaction(new Transaction("ACC-023", LocalDate.of(2012, 1, 10), 1000.0f, "CREDIT", 1000.0f));
        account.addTransaction(new Transaction("ACC-023", LocalDate.of(2012, 1, 13), 2000.0f, "CREDIT", 3000.0f));
        account.addTransaction(new Transaction("ACC-023", LocalDate.of(2012, 1, 14),  500.0f, "DEBIT",  2500.0f));

        // Print the statement
        System.out.println(account.generateStatement());
    }


}
