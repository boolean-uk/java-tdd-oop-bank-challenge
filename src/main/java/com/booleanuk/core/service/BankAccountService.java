package com.booleanuk.core.service;

import com.booleanuk.core.dto.CreateAccountRequestDto;
import com.booleanuk.core.dto.CreateAccountResponseDto;
import com.booleanuk.core.dto.TransactionRequestDto;
import com.booleanuk.core.dto.TransactionResponseDto;
import com.booleanuk.core.repository.IBankAccountRepository;

public class BankAccountService {
    private IBankAccountRepository bankAccountRepository = null;

    // Constructors
    public BankAccountService(IBankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    // Methods
    public CreateAccountResponseDto createAccount(CreateAccountRequestDto createAccountRequestDto) {
        return null;
    }

    public TransactionResponseDto deposit(TransactionRequestDto transactionRequestDto) {
        return null;
    }

    public TransactionResponseDto withdraw(TransactionRequestDto transactionRequestDto) {
        return null;
    }

    public String generateBankAccountStatement(int accountId) {
        return null;
    }
}
