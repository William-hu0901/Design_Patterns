package org.daodao.patterns.decorator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class BasicPaymentProcessor implements PaymentProcessor {
    private static final Logger logger = LoggerFactory.getLogger(BasicPaymentProcessor.class);

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        logger.info("Processing basic payment - Transaction: {}, Amount: {}, Account: {}", 
                   transactionId, amount, accountNumber);
        
        // Simulate basic payment processing
        boolean success = Math.random() > 0.1; // 90% success rate
        logger.info("Basic payment processing result - Transaction: {}, Success: {}", transactionId, success);
        
        return success;
    }

    @Override
    public String getProcessorInfo() {
        return "Basic Payment Processor";
    }
}