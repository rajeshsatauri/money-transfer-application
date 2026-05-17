package com.banking.moneytransfer.service;


import com.banking.moneytransfer.entity.Account;
import com.banking.moneytransfer.exception.AccountNotFoundException;
import com.banking.moneytransfer.exception.InsufficientFundsException;
import com.banking.moneytransfer.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.*;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account createAccount(Account account) {
        if (account.getBalance() == null) {
            account.deposit(BigDecimal.ZERO);
        }
        return repository.save(account);
    }

    public Account getAccount(Long id){
        return repository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }

    public Collection<Account> getAllAccounts(){
        return repository.findAll();
    }

    public Account updateAccount(Long id, Account updatedAccount) {
        Account account = getAccount(id);
        account.setOwner(updatedAccount.getOwner());
        return repository.save(account);
    }

    public void deleteAccount(Long id) {
        if (!repository.deleteById(id)) {
            throw new AccountNotFoundException(id);
        }
    }

    public synchronized boolean transfer(Long fromAcc, Long toAcc, BigDecimal amount) {
        if (fromAcc.equals(toAcc)){
            throw new IllegalArgumentException("Funds cannot be transferred to the same account");
        }

        Account fromAccount = getAccount(fromAcc);
        Account toAccount = getAccount(toAcc);

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(fromAccount.getId(), fromAccount.getBalance(), amount);
        }

        if (fromAccount.withdraw(amount)) {
            toAccount.deposit(amount);
            repository.save(fromAccount);
            repository.save(toAccount);
            return true;
        }
        return false;
    }
}
