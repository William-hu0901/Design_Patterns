package org.daodao.patterns.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class Account {
    private static final Logger logger = LoggerFactory.getLogger(Account.class);
    private String accountNumber;
    private BigDecimal balance;
    private String ownerName;

    public Account(String accountNumber, BigDecimal initialBalance, String ownerName) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.ownerName = ownerName;
        logger.info("Account created - Number: {}, Owner: {}, Initial Balance: {}", accountNumber, ownerName, initialBalance);
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Deposit amount must be positive - Account: {}, Amount: {}", accountNumber, amount);
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        BigDecimal oldBalance = balance;
        balance = balance.add(amount);
        logger.info("Deposit completed - Account: {}, Amount: {}, Balance: {} (was {})", 
                   accountNumber, amount, balance, oldBalance);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Withdrawal amount must be positive - Account: {}, Amount: {}", accountNumber, amount);
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        
        if (balance.compareTo(amount) < 0) {
            logger.error("Insufficient funds for withdrawal - Account: {}, Requested: {}, Available: {}", 
                        accountNumber, amount, balance);
            throw new IllegalArgumentException("Insufficient funds");
        }
        
        BigDecimal oldBalance = balance;
        balance = balance.subtract(amount);
        logger.info("Withdrawal completed - Account: {}, Amount: {}, Balance: {} (was {})", 
                   accountNumber, amount, balance, oldBalance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }
}