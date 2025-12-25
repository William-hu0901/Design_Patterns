package org.daodao.patterns.decorator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class SecurityPaymentProcessor extends PaymentProcessorDecorator {
    private static final Logger logger = LoggerFactory.getLogger(SecurityPaymentProcessor.class);

    public SecurityPaymentProcessor(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        logger.info("SECURITY DECORATOR: Validating payment security - Transaction: {}, Account: {}", transactionId, accountNumber);
        
        // Perform security checks
        if (!isValidAccount(accountNumber)) {
            logger.error("SECURITY DECORATOR: Invalid account number detected - Transaction: {}, Account: {}", transactionId, accountNumber);
            return false;
        }
        
        if (amount.compareTo(new BigDecimal("10000.00")) > 0) {
            logger.warn("SECURITY DECORATOR: High-value transaction detected - Transaction: {}, Amount: {}", transactionId, amount);
            // Additional security validation for high-value transactions
            if (!performAdditionalSecurityCheck(transactionId)) {
                logger.error("SECURITY DECORATOR: Additional security check failed - Transaction: {}", transactionId);
                return false;
            }
        }
        
        logger.info("SECURITY DECORATOR: Security validation passed - Transaction: {}", transactionId);
        return super.processPayment(transactionId, amount, accountNumber);
    }

    private boolean isValidAccount(String accountNumber) {
        // Simple validation: account number should be at least 6 characters and contain only digits
        return accountNumber != null && 
               accountNumber.length() >= 6 && 
               accountNumber.matches("\\d+");
    }

    private boolean performAdditionalSecurityCheck(String transactionId) {
        // Simulate additional security check (90% success rate)
        return Math.random() > 0.1;
    }

    @Override
    public String getProcessorInfo() {
        return "Security -> " + super.getProcessorInfo();
    }
}