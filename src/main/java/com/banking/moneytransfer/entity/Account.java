package com.banking.moneytransfer.entity;

import java.math.BigDecimal;

public class Account {
    private Long id;
    private String owner;
    private BigDecimal balance;

    public Account() {
    }

    public Account(Long id, String owner, BigDecimal balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = this.balance.add(amount);
        }
    }

    public boolean withdraw(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0 ){
            if (this.balance.compareTo(amount) >= 0) {
                this.balance = this.balance.subtract(amount);
                return true;
            }
        } else {
            throw new IllegalArgumentException("Amount not valid for transfer");
        }
        return false;
    }

    @Override
    public String toString() {
        return "Account{ id=" + id + ", owner=" + owner + ", balance=" + balance + "}";
    }
}
