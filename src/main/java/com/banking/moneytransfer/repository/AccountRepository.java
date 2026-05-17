package com.banking.moneytransfer.repository;

import com.banking.moneytransfer.entity.Account;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AccountRepository {

    private final Map<Long, Account> accounts = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();


    public Account save (Account account){
        if (account.getId() == null){
            account.setId(idGenerator.incrementAndGet());
        }
        accounts.put(account.getId(), account);
        return account;
    }

    public Optional<Account> findById(Long id){
        return Optional.ofNullable(accounts.get(id));
    }

    public Collection<Account> findAll(){
        return accounts.values();
    }

    public boolean deleteById(Long id){
        return accounts.remove(id) != null;
    }

    public void clear(){
        accounts.clear();
        idGenerator.set(0);
    }
}
