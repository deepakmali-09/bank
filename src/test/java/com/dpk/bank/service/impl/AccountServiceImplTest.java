package com.dpk.bank.service.impl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.dpk.bank.entity.Account;
import com.dpk.bank.repository.AccountRepository;
import com.dpk.bank.dto.AccountDto;

import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import java.util.Optional;

import static org.mockito.Mockito.*;

class AccountServiceImplTest {


    @Mock
    private AccountRepository accountRepository;


    @InjectMocks
    private AccountServiceImpl accountService;


    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void getAllAccounts() {

        // Arrange
        Account account1 = new Account(
                1L,
                "Dipak",
                5000
        );

        Account account2 = new Account(
                2L,
                "John",
                10000
        );


        List<Account> accounts = Arrays.asList(
                account1,
                account2
        );


        when(accountRepository.findAll())
                .thenReturn(accounts);


        // Act
        List<AccountDto> result = accountService.getAllAccounts();


        // Assert
        assertNotNull(result);

        assertEquals(2, result.size());

        assertEquals(
                "Dipak",
                result.getFirst().getAccountHolderName()
        );

        assertEquals(
                5000,
                result. getFirst().getBalance()
        );


        verify(accountRepository, times(1))
                .findAll();

    }

    @Test
    void createAccount() {

        // Arrange

        AccountDto accountDto = new AccountDto(
                null,
                "Dipak",
                5000
        );


        Account savedAccount = new Account(
                1L,
                "Dipak",
                5000
        );


        when(accountRepository.save(any(Account.class)))
                .thenReturn(savedAccount);


        // Act

        AccountDto result = accountService.createAccount(accountDto);


        // Assert

        assertNotNull(result);

        assertEquals(
                1L,
                result.getId()
        );

        assertEquals(
                "Dipak",
                result.getAccountHolderName()
        );

        assertEquals(
                5000,
                result.getBalance()
        );


        verify(accountRepository, times(1))
                .save(any(Account.class));

    }

    @Test
    void getAccountById_accountExists() {

        // Arrange

        Long accountId = 1L;


        Account account = new Account(
                1L,
                "Dipak",
                5000
        );


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));


        // Act

        AccountDto result =
                accountService.getAccountById(accountId);


        // Assert

        assertNotNull(result);

        assertEquals(
                1L,
                result.getId()
        );

        assertEquals(
                "Dipak",
                result.getAccountHolderName()
        );

        assertEquals(
                5000,
                result.getBalance()
        );


        verify(accountRepository, times(1))
                .findById(accountId);

    }

    @Test
    void getAccountById_accountNotFound() {

        // Arrange

        Long accountId = 99L;


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.empty());


        // Act & Assert

        Exception exception = assertThrows(
                RuntimeException.class,
                () -> accountService.getAccountById(accountId)
        );


        assertEquals(
                "Account does not exists: 99",
                exception.getMessage()
        );


        verify(accountRepository, times(1))
                .findById(accountId);

    }

    @Test
    void deposit_accountExists() {

        // Arrange

        Long accountId = 1L;
        double depositAmount = 2000;


        Account account = new Account(
                1L,
                "Dipak",
                5000
        );


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));


        when(accountRepository.save(any(Account.class)))
                .thenReturn(account);


        // Act

        AccountDto result =
                accountService.deposit(accountId, depositAmount);


        // Assert

        assertNotNull(result);

        assertEquals(
                7000,
                result.getBalance()
        );


        verify(accountRepository, times(1))
                .findById(accountId);


        verify(accountRepository, times(1))
                .save(account);

    }

    @Test
    void deposit_accountNotFound() {

        // Arrange

        Long accountId = 99L;
        double depositAmount = 2000;


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.empty());


        // Act & Assert

        Exception exception = assertThrows(
                RuntimeException.class,
                () -> accountService.deposit(accountId, depositAmount)
        );


        assertEquals(
                "Account does not exists: 99",
                exception.getMessage()
        );


        verify(accountRepository, times(1))
                .findById(accountId);


        verify(accountRepository, never())
                .save(any(Account.class));

    }

    @Test
    void withdraw_accountExistsWithSufficientBalance() {

        // Arrange

        Long accountId = 1L;
        double withdrawAmount = 2000;


        Account account = new Account(
                1L,
                "Dipak",
                5000
        );


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));


        when(accountRepository.save(any(Account.class)))
                .thenReturn(account);


        // Act

        AccountDto result =
                accountService.withdraw(accountId, withdrawAmount);


        // Assert

        assertNotNull(result);

        assertEquals(
                3000,
                result.getBalance()
        );


        verify(accountRepository, times(1))
                .findById(accountId);


        verify(accountRepository, times(1))
                .save(account);

    }

    @Test
    void withdraw_accountNotFound() {

        // Arrange

        Long accountId = 99L;
        double withdrawAmount = 2000;


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.empty());


        // Act & Assert

        Exception exception = assertThrows(
                RuntimeException.class,
                () -> accountService.withdraw(accountId, withdrawAmount)
        );


        assertEquals(
                "Account does not exists: 99",
                exception.getMessage()
        );


        verify(accountRepository, times(1))
                .findById(accountId);


        verify(accountRepository, never())
                .save(any(Account.class));

    }

    @Test
    void withdraw_insufficientBalance() {

        // Arrange

        Long accountId = 1L;
        double withdrawAmount = 7000;


        Account account = new Account(
                1L,
                "Dipak",
                5000
        );


        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));


        // Act & Assert

        Exception exception = assertThrows(
                RuntimeException.class,
                () -> accountService.withdraw(accountId, withdrawAmount)
        );


        assertEquals(
                "Insufficient balance",
                exception.getMessage()
        );


        verify(accountRepository, times(1))
                .findById(accountId);


        verify(accountRepository, never())
                .save(any(Account.class));

    }

}
