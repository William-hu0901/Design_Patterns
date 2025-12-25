package org.daodao.patterns.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class WithdrawCommand implements Command {
    private static final Logger logger = LoggerFactory.getLogger(WithdrawCommand.class);
    private Account account;
    private BigDecimal amount;
    private BigDecimal previousBalance;

    public WithdrawCommand(Account account, BigDecimal amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void execute() {
        logger.info("Executing withdraw command - Account: {}, Amount: {}", account.getAccountNumber(), amount);
        previousBalance = account.getBalance();
        account.withdraw(amount);
        logger.info("Withdraw command executed - Account: {}, New Balance: {}", account.getAccountNumber(), account.getBalance());
    }

    @Override
    public void undo() {
        logger.info("Undoing withdraw command - Account: {}, Amount: {}", account.getAccountNumber(), amount);
        account.deposit(amount);
        logger.info("Withdraw command undone - Account: {}, Balance restored to: {}", account.getAccountNumber(), previousBalance);
    }
}