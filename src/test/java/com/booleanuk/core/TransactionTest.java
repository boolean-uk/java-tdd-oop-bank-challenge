package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class TransactionTest {

    @Test
    void creditTransaction_storesAllFields() {
        LocalDate date = LocalDate.of(2012, 1, 13);
        Transaction tx = new Transaction("ACC-1", date, 2000.0f, "CREDIT", 3000.0f);

        Assertions.assertEquals("ACC-1", tx.getAccountId());
        Assertions.assertEquals(date, tx.getDate());
        Assertions.assertEquals(2000.0f, tx.getAmount(), 0.0001f);
        Assertions.assertEquals("CREDIT", tx.getType());
        Assertions.assertEquals(3000.0f, tx.getBalanceAtTime(), 0.0001f);
    }

    @Test
    void debitTransaction_storesAllFields() {
        LocalDate date = LocalDate.of(2012, 1, 14);
        Transaction tx = new Transaction("ACC-1", date, 500.0f, "DEBIT", 2500.0f);

        Assertions.assertEquals("ACC-1", tx.getAccountId());
        Assertions.assertEquals(date, tx.getDate());
        Assertions.assertEquals(500.0f, tx.getAmount(), 0.0001f);
        Assertions.assertEquals("DEBIT", tx.getType());
        Assertions.assertEquals(2500.0f, tx.getBalanceAtTime(), 0.0001f);
    }
}
