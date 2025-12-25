package org.daodao.patterns.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class DepositCommand implements Command {
    private static final Logger logger = LoggerFactory.getLogger(DepositCommand.class);
    private Account account;
    private BigDecimal amount;
    private BigDecimal previousBalance;

    public DepositCommand(Account account, BigDecimal amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void execute() {
        logger.info("Executing deposit command - Account: {}, Amount: {}", account.getAccountNumber(), amount);
        previousBalance = account.getBalance();
        account.deposit(amount);
        logger.info("Deposit command executed - Account: {}, New Balance: {}", account.getAccountNumber(), account.getBalance());
    }

    @Override
    public void undo() {
        logger.info("Undoing deposit command - Account: {}, Amount: {}", account.getAccountNumber(), amount);
        account.withdraw(amount);
        logger.info("Deposit command undone - Account: {}, Balance restored to: {}", account.getAccountNumber(), previousBalance);
    }
}