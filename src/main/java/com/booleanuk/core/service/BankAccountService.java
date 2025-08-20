package com.booleanuk.core.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

import com.booleanuk.core.dto.*;
import com.booleanuk.core.enums.TransactionType;
import com.booleanuk.core.model.BankAccount;
import com.booleanuk.core.model.OverdraftRequest;
import com.booleanuk.core.model.Transaction;
import com.booleanuk.core.repository.IBankAccountRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class BankAccountService {
    private IBankAccountRepository bankAccountRepository = null;

    // Twilio
    private static final String ACCOUNT_SID = ""; // removed because push not allowed
    private static final String AUTH_TOKEN = ""; // removed because push not allowed
    private static final String FROM_NUMBER = ""; // removed because push not allowed

    static {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
    }

    // Constructors
    public BankAccountService(IBankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    // Methods
    public CreateAccountResponseDto createAccount(CreateAccountRequestDto createAccountRequestDto) {
        int accountId = bankAccountRepository.getAccounts().size() + 1;
        BankAccount account = new BankAccount(
                accountId,
                createAccountRequestDto.accountType(),
                BigDecimal.valueOf(0),
                createAccountRequestDto.userId()
        );

        bankAccountRepository.createAccount(account);
        return new CreateAccountResponseDto(
                true,
                "Account created",
                accountId,
                createAccountRequestDto.userId(),
                createAccountRequestDto.accountType().toString()
        );
    }

    public TransactionResponseDto deposit(TransactionRequestDto transactionRequestDto) {
        int transactionId = bankAccountRepository
                .findBankAccountById(transactionRequestDto.accountId())
                .getTransactions().size() + 1;

        // Not used since started working on extension:
        // BankAccount account = bankAccountRepository.findBankAccountById(transactionRequestDto.accountId());
        // account.setBalance(account.getBalance().add(transactionRequestDto.amount()));

        bankAccountRepository.saveTransaction(transactionRequestDto.accountId(),
                new Transaction(
                        transactionId,
                        transactionRequestDto.amount(),
                        transactionRequestDto.transactionType(),
                        transactionRequestDto.date()
                )
        );

        return new TransactionResponseDto(
                true,
                "Deposit successful",
                transactionRequestDto.accountId(),
                bankAccountRepository.findBankAccountById(transactionRequestDto.accountId()).getAccountType().toString(),
                transactionRequestDto.transactionType().toString(),
                transactionRequestDto.amount(),
                transactionRequestDto.date(),
                false
        );
    }

    public TransactionResponseDto withdraw(TransactionRequestDto transactionRequestDto) {
        // BigDecimal currentBalance = bankAccountRepository.findBankAccountById(transactionRequestDto.accountId()).getBalance();

        BigDecimal currentBalance = BigDecimal.valueOf(0);
        BankAccount account = bankAccountRepository.findBankAccountById(transactionRequestDto.accountId());
        List<Transaction> transactions = account.getTransactions();
        for (Transaction t : transactions) {
            if (t.getTransactionType().equals(TransactionType.DEPOSIT)) {
                currentBalance = currentBalance.add(t.getAmount());
            } else if (t.getTransactionType().equals(TransactionType.WITHDRAW)) {
                currentBalance = currentBalance.subtract(t.getAmount());
            }
        }

        if (currentBalance.doubleValue() < transactionRequestDto.amount().doubleValue()) {

            int overdraftId = bankAccountRepository.getOverdraftRequests().size() + 1;

            bankAccountRepository.addOverdraftRequest(
                    new OverdraftRequest(
                            overdraftId,
                            transactionRequestDto.accountId(),
                            transactionRequestDto.amount()
                    )
            );

            return new TransactionResponseDto(
                    false,
                    "Insufficient funds",
                    transactionRequestDto.accountId(),
                    bankAccountRepository.findBankAccountById(transactionRequestDto.accountId()).getAccountType().toString(),
                    transactionRequestDto.transactionType().toString(),
                    BigDecimal.valueOf(0),
                    transactionRequestDto.date(),
                    true
            );
        } else {
            int transactionId = bankAccountRepository
                    .findBankAccountById(transactionRequestDto.accountId())
                    .getTransactions().size() + 1;

            // Not used since started working on extension:
            // BankAccount account = bankAccountRepository.findBankAccountById(transactionRequestDto.accountId());
            // account.setBalance(currentBalance.subtract(transactionRequestDto.amount()));

            bankAccountRepository.saveTransaction(account.getId(),
                    new Transaction(
                            transactionId,
                            transactionRequestDto.amount(),
                            transactionRequestDto.transactionType(),
                            transactionRequestDto.date()
                    )
            );

            return new TransactionResponseDto(
                    true,
                    "Withdraw successful",
                    transactionRequestDto.accountId(),
                    account.getAccountType().toString(),
                    transactionRequestDto.transactionType().toString().toUpperCase(Locale.ROOT),
                    transactionRequestDto.amount(),
                    transactionRequestDto.date(),
                    false
            );
        }
    }

    public String generateBankAccountStatement(int accountId) {
        BankAccount account = bankAccountRepository.findBankAccountById(accountId);
        List<Transaction> transactions = new ArrayList<>(account.getTransactions());

        // Sort transactions by date ascending for balance calculation
        transactions.sort(Comparator.comparing(Transaction::getDate));

        List<BigDecimal> balances = new ArrayList<>();
        BigDecimal runningBalance = BigDecimal.ZERO;
        for (Transaction t : transactions) {
            if (t.getTransactionType().toString().equalsIgnoreCase("DEPOSIT")) {
                runningBalance = runningBalance.add(t.getAmount());
            } else {
                runningBalance = runningBalance.subtract(t.getAmount());
            }
            balances.add(runningBalance);
        }

        // Prepare lines in descending order
        StringBuilder sb = new StringBuilder();
        sb.append("date       || credit  || debit  || balance\n");
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            String date = String.format("%02d/%02d/%d", t.getDate().getDayOfMonth(), t.getDate().getMonthValue(), t.getDate().getYear());
            String credit = t.getTransactionType().toString().equalsIgnoreCase("DEPOSIT") ? String.format(Locale.US, "%.2f", t.getAmount()) : "";
            String debit = t.getTransactionType().toString().equalsIgnoreCase("WITHDRAW") ? String.format(Locale.US, "%.2f", t.getAmount()) : "";
            String balance = String.format(Locale.US, "%.2f", balances.get(i));
            sb.append(String.format("%-10s || %-7s || %-6s || %s\n", date, credit, debit, balance));
        }

        return sb.toString();
    }

    public ReviewOverdraftResponseDto reviewOverdraftRequest(int overdraftId, boolean approve) {
        OverdraftRequest overdraftRequest = bankAccountRepository.getOverdraftRequestById(overdraftId);
        BankAccount account = bankAccountRepository.findBankAccountById(overdraftRequest.getAccountId());

        if (approve) {
            // Approve the overdraft request
            int transactionId = account.getTransactions().size() + 1;
            bankAccountRepository.saveTransaction(account.getId(),
                    new Transaction(
                            transactionId,
                            overdraftRequest.getAmount(),
                            TransactionType.OVERDRAFT,
                            java.time.LocalDate.now()
                    )
            );
            return new ReviewOverdraftResponseDto(true, "Overdraft approved", overdraftRequest.getAccountId(), overdraftRequest.getAmount());
        } else {
            // Reject the overdraft request
            return new ReviewOverdraftResponseDto(false, "Overdraft rejected", overdraftRequest.getAccountId(), BigDecimal.ZERO);
        }
    }

    public void sendBankStatementSms(int accountId, String toPhoneNumber) {
        String statement = generateBankAccountStatement(accountId);

        Message.creator(
                new com.twilio.type.PhoneNumber(toPhoneNumber),
                new com.twilio.type.PhoneNumber(FROM_NUMBER),
                statement
        ).create();
    }
}


/*

<date       || credit  || debit  || balance
14/01/2012 ||         || 500.00 || 2500.00
13/01/2012 || 2000.00 ||        || 3000.00
10/01/2012 || 1000.00 ||        || 1000.00


<date       || credit  || debit   || balance
14/01/2012 ||         || 500.00  || 2500.00
13/01/2012 || 2000.00 ||         || 3000.00
10/01/2012 || 1000.00 ||         || 1000.00
 */