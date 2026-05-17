package com.banking.moneytransfer;

import com.banking.moneytransfer.entity.Account;
import com.banking.moneytransfer.exception.AccountNotFoundException;
import com.banking.moneytransfer.repository.AccountRepository;
import com.banking.moneytransfer.service.AccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest (classes = MoneyTransferApplication.class)
public class AccountServiceTest {
    @Autowired
    private AccountService accountService;

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void testCreateAccount() {
        Account account = new Account(null, "Test User", new BigDecimal("100.00"));
        Account accountCreated = accountService.createAccount(account);
        assertNotNull(accountCreated.getId());
        assertEquals("Test User", accountCreated.getOwner());
        assertEquals(new BigDecimal("100.00"), accountCreated.getBalance());
    }

    @Test
    void testGetAccount(){
        Account account = new Account(null, "Test User", new BigDecimal("100.00"));
        Account accountCreated = accountService.createAccount(account);
        Account accountFound = accountService.getAccount(accountCreated.getId());
        assertNotNull(accountFound);
        assertEquals(accountCreated.getId(), accountFound.getId());
    }

    @Test
    void testTransferMoneySuccess(){
        Account fromAccount = accountService.createAccount(new Account(null, "Test User 1", new BigDecimal("100.00")));
        Account toAccount = accountService.createAccount(new Account(null, "Test User 2", new BigDecimal("50.00")));

        boolean result = accountService.transfer(fromAccount.getId(), toAccount.getId(), new BigDecimal("50.00"));
        assertTrue(result);
        assertEquals(new BigDecimal("50.00"), accountService.getAccount(fromAccount.getId()).getBalance());
        assertEquals(new BigDecimal("100.00"), accountService.getAccount(toAccount.getId()).getBalance());
    }

    @Test
    void testTransferMoneyFromAccountNotFound(){
        Account toAccount = new Account(null, "Test User 2", new BigDecimal("50.00"));

        Exception exception =
                assertThrows(AccountNotFoundException.class, () ->
                {accountService.transfer(1L, toAccount.getId(), new BigDecimal("75.00"));});

        assertEquals(("Account not found with id: 1"), exception.getMessage());
    }

    @Test
    void testTransferInvalidAmount(){
        Account fromAccount = accountService.createAccount(new Account(null, "Test User 1", new BigDecimal("100.00")));
        Account toAccount = accountService.createAccount(new Account(null, "Test User 2", new BigDecimal("50.00")));

        boolean result = accountService.transfer(fromAccount.getId(), toAccount.getId(), new BigDecimal("-50.00"));
        assertFalse(result);

        boolean zeroTransferAmount = accountService.transfer(fromAccount.getId(), toAccount.getId(), BigDecimal.ZERO);
        assertFalse(zeroTransferAmount);
        assertEquals(new BigDecimal("100.00"), accountService.getAccount(fromAccount.getId()).getBalance());
        assertEquals(new BigDecimal("50.00"), accountService.getAccount(toAccount.getId()).getBalance());
    }

    @Test
    void testDeleteAccountSuccess(){
        Account account = accountService.createAccount(new Account(null, "Test User", new BigDecimal("100.00")));
        Long accountId = account.getId();

        assertDoesNotThrow(() -> accountService.deleteAccount(accountId));
        assertThrows(AccountNotFoundException.class, () -> accountService.getAccount(accountId));
    }

    @Test
    void testUpdateAccountSuccess(){
        Account account = accountService.createAccount(new Account(null, "Test User", new BigDecimal("100.00")));
        Long accountId = account.getId();

        Account accUpdates = new Account(null, "Test User - Updated", null);
        Account updAccount = accountService.updateAccount(accountId, accUpdates);

        assertEquals("Test User - Updated", updAccount.getOwner());
        assertEquals(accountId, updAccount.getId());
        assertEquals(new BigDecimal("100.00"), updAccount.getBalance());
    }
}
