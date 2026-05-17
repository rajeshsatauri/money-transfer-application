package com.banking.moneytransfer.controller;

import com.banking.moneytransfer.dto.TransferRequest;
import com.banking.moneytransfer.entity.Account;
import com.banking.moneytransfer.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Collection;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Account> create(@RequestBody Account account) {
        Account newAccount = service.createAccount(account);
        return new ResponseEntity<>(newAccount, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAccount(id));
    }

    @GetMapping
    public ResponseEntity<Collection<Account>> getAllAccounts() {
        return new ResponseEntity<>(service.getAllAccounts(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@PathVariable Long id, @RequestBody Account account){
        return ResponseEntity.ok(service.updateAccount(id, account));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteAccount(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferRequest request) {
        boolean success = service.transfer(request.getFromAccount(), request.getToAccount(), request.getAmount());

        if (success){
            return new ResponseEntity<>("Transfer successful", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Transfer failed due to insufficient funds or invalid amount", HttpStatus.BAD_REQUEST);
        }
    }
}
