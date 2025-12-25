package org.daodao.patterns.command;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CommandProcessorTest {
    private static final Logger logger = LoggerFactory.getLogger(CommandProcessorTest.class);

    @Test
    public void testDepositCommand() {
        logger.info("Testing deposit command");
        
        Account account = new Account("ACC001", new BigDecimal("1000.00"), "John Doe");
        Command depositCommand = new DepositCommand(account, new BigDecimal("500.00"));
        
        assertEquals(new BigDecimal("1000.00"), account.getBalance(), "Initial balance should be $1000.00");
        
        depositCommand.execute();
        assertEquals(new BigDecimal("1500.00"), account.getBalance(), "Balance should be $1500.00 after deposit");
        
        depositCommand.undo();
        assertEquals(new BigDecimal("1000.00"), account.getBalance(), "Balance should be restored to $1000.00 after undo");
        
        logger.info("Deposit command test completed");
    }

    @Test
    public void testWithdrawCommand() {
        logger.info("Testing withdraw command");
        
        Account account = new Account("ACC002", new BigDecimal("2000.00"), "Jane Smith");
        Command withdrawCommand = new WithdrawCommand(account, new BigDecimal("300.00"));
        
        assertEquals(new BigDecimal("2000.00"), account.getBalance(), "Initial balance should be $2000.00");
        
        withdrawCommand.execute();
        assertEquals(new BigDecimal("1700.00"), account.getBalance(), "Balance should be $1700.00 after withdrawal");
        
        withdrawCommand.undo();
        assertEquals(new BigDecimal("2000.00"), account.getBalance(), "Balance should be restored to $2000.00 after undo");
        
        logger.info("Withdraw command test completed");
    }

    @Test
    public void testTransferCommand() {
        logger.info("Testing transfer command");
        
        Account account1 = new Account("ACC003", new BigDecimal("1000.00"), "Alice");
        Account account2 = new Account("ACC004", new BigDecimal("500.00"), "Bob");
        Command transferCommand = new TransferCommand(account1, account2, new BigDecimal("200.00"));
        
        assertEquals(new BigDecimal("1000.00"), account1.getBalance(), "Account1 initial balance should be $1000.00");
        assertEquals(new BigDecimal("500.00"), account2.getBalance(), "Account2 initial balance should be $500.00");
        
        transferCommand.execute();
        assertEquals(new BigDecimal("800.00"), account1.getBalance(), "Account1 balance should be $800.00 after transfer");
        assertEquals(new BigDecimal("700.00"), account2.getBalance(), "Account2 balance should be $700.00 after transfer");
        
        transferCommand.undo();
        assertEquals(new BigDecimal("1000.00"), account1.getBalance(), "Account1 balance should be restored to $1000.00 after undo");
        assertEquals(new BigDecimal("500.00"), account2.getBalance(), "Account2 balance should be restored to $500.00 after undo");
        
        logger.info("Transfer command test completed");
    }

    @Test
    public void testCommandProcessor() {
        logger.info("Testing command processor with deposit and withdrawal");
        
        CommandProcessor processor = new CommandProcessor();
        Account account = new Account("ACC005", new BigDecimal("1000.00"), "Charlie");
        
        Command depositCommand = new DepositCommand(account, new BigDecimal("300.00"));
        Command withdrawCommand = new WithdrawCommand(account, new BigDecimal("200.00"));
        
        // Execute deposit
        processor.executeCommand(depositCommand);
        assertEquals(new BigDecimal("1300.00"), account.getBalance(), "Balance should be $1300.00 after deposit");
        
        // Execute withdrawal
        processor.executeCommand(withdrawCommand);
        assertEquals(new BigDecimal("1100.00"), account.getBalance(), "Balance should be $1100.00 after withdrawal");
        
        // Undo withdrawal
        processor.undo();
        assertEquals(new BigDecimal("1300.00"), account.getBalance(), "Balance should be $1300.00 after undoing withdrawal");
        
        // Undo deposit
        processor.undo();
        assertEquals(new BigDecimal("1000.00"), account.getBalance(), "Balance should be $1000.00 after undoing deposit");
        
        logger.info("Command processor test completed");
    }

    @Test
    public void testCommandProcessorRedo() {
        logger.info("Testing command processor redo functionality");
        
        CommandProcessor processor = new CommandProcessor();
        Account account = new Account("ACC006", new BigDecimal("1000.00"), "David");
        
        Command depositCommand = new DepositCommand(account, new BigDecimal("400.00"));
        Command withdrawCommand = new WithdrawCommand(account, new BigDecimal("100.00"));
        
        // Execute both commands
        processor.executeCommand(depositCommand);
        processor.executeCommand(withdrawCommand);
        assertEquals(new BigDecimal("1300.00"), account.getBalance(), "Balance should be $1300.00 after both operations");
        
        // Undo both commands
        processor.undo(); // Undo withdrawal
        assertEquals(new BigDecimal("1400.00"), account.getBalance(), "Balance should be $1400.00 after undoing withdrawal");
        
        processor.undo(); // Undo deposit
        assertEquals(new BigDecimal("1000.00"), account.getBalance(), "Balance should be $1000.00 after undoing deposit");
        
        // Redo deposit
        processor.redo();
        assertEquals(new BigDecimal("1400.00"), account.getBalance(), "Balance should be $1400.00 after redoing deposit");
        
        // Redo withdrawal
        processor.redo();
        assertEquals(new BigDecimal("1300.00"), account.getBalance(), "Balance should be $1300.00 after redoing withdrawal");
        
        logger.info("Command processor redo test completed");
    }

    @Test
    public void testTransferWithCommandProcessor() {
        logger.info("Testing transfer command with command processor");
        
        CommandProcessor processor = new CommandProcessor();
        Account account1 = new Account("ACC007", new BigDecimal("2000.00"), "Eve");
        Account account2 = new Account("ACC008", new BigDecimal("1000.00"), "Frank");
        
        Command transferCommand = new TransferCommand(account1, account2, new BigDecimal("500.00"));
        
        assertEquals(new BigDecimal("2000.00"), account1.getBalance(), "Account1 initial balance should be $2000.00");
        assertEquals(new BigDecimal("1000.00"), account2.getBalance(), "Account2 initial balance should be $1000.00");
        
        // Execute transfer
        processor.executeCommand(transferCommand);
        assertEquals(new BigDecimal("1500.00"), account1.getBalance(), "Account1 balance should be $1500.00 after transfer");
        assertEquals(new BigDecimal("1500.00"), account2.getBalance(), "Account2 balance should be $1500.00 after transfer");
        
        // Undo transfer
        processor.undo();
        assertEquals(new BigDecimal("2000.00"), account1.getBalance(), "Account1 balance should be restored to $2000.00 after undo");
        assertEquals(new BigDecimal("1000.00"), account2.getBalance(), "Account2 balance should be restored to $1000.00 after undo");
        
        logger.info("Transfer with command processor test completed");
    }

    @Test
    public void testInvalidWithdrawal() {
        logger.info("Testing invalid withdrawal (insufficient funds)");
        
        Account account = new Account("ACC009", new BigDecimal("100.00"), "Grace");
        
        // Attempt to withdraw more than available balance
        assertThrows(IllegalArgumentException.class, () -> {
            Command withdrawCommand = new WithdrawCommand(account, new BigDecimal("200.00"));
            withdrawCommand.execute();
        });
        
        assertEquals(new BigDecimal("100.00"), account.getBalance(), "Balance should remain $100.00 after failed withdrawal");
        logger.info("Invalid withdrawal test completed");
    }

    @Test
    public void testInvalidDeposit() {
        logger.info("Testing invalid deposit (negative amount)");
        
        Account account = new Account("ACC010", new BigDecimal("100.00"), "Henry");
        
        // Attempt to deposit negative amount
        assertThrows(IllegalArgumentException.class, () -> {
            Command depositCommand = new DepositCommand(account, new BigDecimal("-50.00"));
            depositCommand.execute();
        });
        
        assertEquals(new BigDecimal("100.00"), account.getBalance(), "Balance should remain $100.00 after failed deposit");
        logger.info("Invalid deposit test completed");
    }
}