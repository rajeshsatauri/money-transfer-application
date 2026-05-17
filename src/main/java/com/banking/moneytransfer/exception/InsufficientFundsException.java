package com.banking.moneytransfer.exception;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(Long accountId, BigDecimal balance, BigDecimal amount) {
        super(String.format("Account %d has insufficient funds. Balance: %.2f, Requested transfer amount: %.2f",
                accountId, balance, amount));
    }
}
