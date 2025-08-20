package com.booleanuk.core.service;

import com.booleanuk.core.dto.CreateAccountRequestDto;
import com.booleanuk.core.dto.CreateAccountResponseDto;
import com.booleanuk.core.dto.TransactionRequestDto;
import com.booleanuk.core.dto.TransactionResponseDto;
import com.booleanuk.core.enums.AccountType;
import com.booleanuk.core.enums.TransactionType;
import com.booleanuk.core.repository.BankAccountRepositoryStub;
import com.booleanuk.core.repository.IBankAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountServiceTest {
        private IBankAccountRepository repository;
        private BankAccountService service;

        @BeforeEach
        void setUp() {
                repository = new BankAccountRepositoryStub();
                service = new BankAccountService(repository);
        }

        @Test
        void customerCreatesNewCurrentAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto result = service.createAccount(request);
                assertNotNull(result);
                assertTrue(result.success());
                assertEquals("Account created", result.message());
                assertEquals(1, result.userId());
                assertEquals("CURRENT", result.accountType());
        }

        @Test
        void customerCreatesNewSavingsAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
                CreateAccountResponseDto result = service.createAccount(request);
                assertNotNull(result);
                assertTrue(result.success());
                assertEquals("Account created", result.message());
                assertEquals(1, result.userId());
                assertEquals("SAVINGS", result.accountType());
        }

        @Test
        void customerDepositsMoneyIntoCurrentAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto deposit = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(100), TransactionType.DEPOSIT, LocalDate.now());
                TransactionResponseDto result = service.deposit(deposit);
                assertTrue(result.success());
                assertEquals("Deposit successful", result.message());
                assertEquals("CURRENT", result.accountType());
                assertEquals("DEPOSIT", result.transactionType());
                assertEquals(BigDecimal.valueOf(100), result.amount());
        }

        @Test
        void customerDepositsMoneyIntoSavingsAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto deposit = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(100), TransactionType.DEPOSIT, LocalDate.now());
                TransactionResponseDto result = service.deposit(deposit);
                assertTrue(result.success());
                assertEquals("Deposit successful", result.message());
                assertEquals("SAVINGS", result.accountType());
                assertEquals("DEPOSIT", result.transactionType());
                assertEquals(BigDecimal.valueOf(100), result.amount());
        }

        @Test
        void customerTriesToWithdrawMoreFundsThanTheyHaveFromCurrent() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto withdraw = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(1000), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(withdraw);
                assertFalse(result.success());
                assertEquals("Insufficient funds", result.message());
                assertEquals("CURRENT", result.accountType());
                assertEquals("WITHDRAW", result.transactionType());
                assertEquals(BigDecimal.valueOf(0), result.amount());
        }

        @Test
        void customerTriesToWithdrawMoreFundsThanTheyHaveFromSavings() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto withdraw = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(1000), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(withdraw);
                assertFalse(result.success());
                assertEquals("Insufficient funds", result.message());
                assertEquals("SAVINGS", result.accountType());
                assertEquals("WITHDRAW", result.transactionType());
                assertEquals(BigDecimal.valueOf(0), result.amount());
        }

        @Test
        void customerWithdrawsFromCurrentAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                service.deposit(new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(100), TransactionType.DEPOSIT, LocalDate.now()));
                TransactionRequestDto withdraw = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(50), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(withdraw);
                assertTrue(result.success());
                assertEquals("Withdraw successful", result.message());
                assertEquals("CURRENT", result.accountType());
                assertEquals("WITHDRAW", result.transactionType());
                assertEquals(BigDecimal.valueOf(50), result.amount());
        }

        @Test
        void customerWithdrawsFromSavingsAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
                CreateAccountResponseDto account = service.createAccount(request);
                service.deposit(new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(100), TransactionType.DEPOSIT, LocalDate.now()));
                TransactionRequestDto withdraw = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(75), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(withdraw);
                assertTrue(result.success());
                assertEquals("Withdraw successful", result.message());
                assertEquals("SAVINGS", result.accountType());
                assertEquals("WITHDRAW", result.transactionType());
                assertEquals(BigDecimal.valueOf(75), result.amount());
        }

        @Test
        void customerGeneratesBankStatementFromCurrentAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                service.deposit(
                        new TransactionRequestDto(
                                1,
                                BigDecimal.valueOf(1000),
                                TransactionType.DEPOSIT,
                                LocalDate.of(2012, 1, 10)
                        )
                );
                service.deposit(
                        new TransactionRequestDto(
                                1,
                                BigDecimal.valueOf(2000),
                                TransactionType.DEPOSIT,
                                LocalDate.of(2012, 1, 13)
                        )
                );
                service.deposit(
                        new TransactionRequestDto(
                                1,
                                BigDecimal.valueOf(500),
                                TransactionType.WITHDRAW,
                                LocalDate.of(2012, 1, 14)
                        )
                );

                String statement = service.generateBankAccountStatement(account.accountId());
                String expected = """
                    date       || credit  || debit  || balance
                    14/01/2012 ||         || 500.00 || 2500.00
                    13/01/2012 || 2000.00 ||        || 3000.00
                    10/01/2012 || 1000.00 ||        || 1000.00
                    """;
                assertEquals(expected, statement);
        }

        @Test
        void customerGeneratesBankStatementFromSavingsAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
                CreateAccountResponseDto account = service.createAccount(request);
                service.deposit(
                        new TransactionRequestDto(
                                1,
                                BigDecimal.valueOf(1000),
                                TransactionType.DEPOSIT,
                                LocalDate.of(2012, 1, 10)
                        )
                );
                service.deposit(
                        new TransactionRequestDto(
                                1,
                                BigDecimal.valueOf(2000),
                                TransactionType.DEPOSIT,
                                LocalDate.of(2012, 1, 13)
                        )
                );
                service.deposit(
                        new TransactionRequestDto(
                                1,
                                BigDecimal.valueOf(500),
                                TransactionType.WITHDRAW,
                                LocalDate.of(2012, 1, 14)
                        )
                );

                String statement = service.generateBankAccountStatement(account.accountId());
                String expected = """
                    date       || credit  || debit  || balance
                    14/01/2012 ||         || 500.00 || 2500.00
                    13/01/2012 || 2000.00 ||        || 3000.00
                    10/01/2012 || 1000.00 ||        || 1000.00
                    """;
                assertEquals(expected, statement);
        }


        // Extensions
        @Test
        void customerRequestsOverdraftOnCurrentAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto overdraftRequest = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(500), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(overdraftRequest);
                assertFalse(result.success());
                assertEquals("Insufficient funds", result.message());
                assertEquals("CURRENT", result.accountType());
                assertEquals("WITHDRAW", result.transactionType());
                assertEquals(BigDecimal.valueOf(0), result.amount());
                assertTrue(result.overdraftRequest());
        }

        @Test
        void customerRequestsOverdraftOnSavingsAccount() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto overdraftRequest = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(500), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(overdraftRequest);
                assertFalse(result.success());
                assertEquals("Insufficient funds", result.message());
                assertEquals("SAVINGS", result.accountType());
                assertEquals("WITHDRAW", result.transactionType());
                assertEquals(BigDecimal.valueOf(0), result.amount());
                assertTrue(result.overdraftRequest());
        }

        @Test
        void managerApprovesOverdraftRequest() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto overdraftRequest = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(500), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(overdraftRequest);
                assertFalse(result.success());
                assertEquals("Insufficient funds", result.message());
                assertTrue(result.overdraftRequest());

                // Approve the overdraft request
                var reviewResult = service.reviewOverdraftRequest(1, true);
                assertTrue(reviewResult.approved());
                assertEquals("Overdraft approved", reviewResult.message());
        }

        @Test
        void managerRejectsOverdraftRequest() {
                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.CURRENT);
                CreateAccountResponseDto account = service.createAccount(request);
                TransactionRequestDto overdraftRequest = new TransactionRequestDto(account.accountId(), BigDecimal.valueOf(500), TransactionType.WITHDRAW, LocalDate.now());
                TransactionResponseDto result = service.withdraw(overdraftRequest);
                assertFalse(result.success());
                assertEquals("Insufficient funds", result.message());
                assertTrue(result.overdraftRequest());

                // Reject the overdraft request
                var reviewResult = service.reviewOverdraftRequest(1, false);
                assertFalse(reviewResult.approved());
                assertEquals("Overdraft rejected", reviewResult.message());
        }

//        @Test
//        void sendSms() {
//                CreateAccountRequestDto request = new CreateAccountRequestDto(1, AccountType.SAVINGS);
//                CreateAccountResponseDto account = service.createAccount(request);
//                service.deposit(
//                        new TransactionRequestDto(
//                                1,
//                                BigDecimal.valueOf(1000),
//                                TransactionType.DEPOSIT,
//                                LocalDate.of(2012, 1, 10)
//                        )
//                );
//                service.deposit(
//                        new TransactionRequestDto(
//                                1,
//                                BigDecimal.valueOf(2000),
//                                TransactionType.DEPOSIT,
//                                LocalDate.of(2012, 1, 13)
//                        )
//                );
//                service.deposit(
//                        new TransactionRequestDto(
//                                1,
//                                BigDecimal.valueOf(500),
//                                TransactionType.WITHDRAW,
//                                LocalDate.of(2012, 1, 14)
//                        )
//                );
//
//                // Sending sms worked!
//                service.sendBankStatementSms(account.accountId(), "+46704320616");
//                assertTrue(true);
//        }

}
