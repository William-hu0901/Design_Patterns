package org.daodao.patterns.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class TransferCommand implements Command {
    private static final Logger logger = LoggerFactory.getLogger(TransferCommand.class);
    private Account fromAccount;
    private Account toAccount;
    private BigDecimal amount;
    private BigDecimal fromBalanceBefore;
    private BigDecimal toBalanceBefore;

    public TransferCommand(Account fromAccount, Account toAccount, BigDecimal amount) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }

    @Override
    public void execute() {
        logger.info("Executing transfer command - From: {}, To: {}, Amount: {}", 
                   fromAccount.getAccountNumber(), toAccount.getAccountNumber(), amount);
        
        // Save balances before transfer
        fromBalanceBefore = fromAccount.getBalance();
        toBalanceBefore = toAccount.getBalance();
        
        // Perform the transfer
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
        
        logger.info("Transfer command executed - From: {} (new balance: {}), To: {} (new balance: {})", 
                   fromAccount.getAccountNumber(), fromAccount.getBalance(), 
                   toAccount.getAccountNumber(), toAccount.getBalance());
    }

    @Override
    public void undo() {
        logger.info("Undoing transfer command - From: {}, To: {}, Amount: {}", 
                   fromAccount.getAccountNumber(), toAccount.getAccountNumber(), amount);
        
        // Reverse the transfer
        toAccount.withdraw(amount);
        fromAccount.deposit(amount);
        
        logger.info("Transfer command undone - From: {} (balance restored to: {}), To: {} (balance restored to: {})", 
                   fromAccount.getAccountNumber(), fromBalanceBefore, 
                   toAccount.getAccountNumber(), toBalanceBefore);
    }
}