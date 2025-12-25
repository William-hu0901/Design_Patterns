package org.daodao.patterns.factory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class StandardPaymentProcessor extends PaymentProcessor {
    private static final Logger logger = LoggerFactory.getLogger(StandardPaymentProcessor.class);

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        validatePayment(amount); // Validate before processing
        
        logger.info("Processing standard payment - Transaction: {}, Amount: {}, Account: {}", 
                   transactionId, amount, accountNumber);
        
        try {
            // Simulate payment processing
            boolean success = Math.random() > 0.2; // 80% success rate
            
            if (success) {
                logger.info("Standard payment processed successfully - Transaction: {}", transactionId);
                return true;
            } else {
                logger.warn("Standard payment failed - Transaction: {}", transactionId);
                return false;
            }
        } catch (Exception e) {
            logger.error("Error processing standard payment: {}", e.getMessage());
            return false;
        }
    }

    @Override
    public String getProcessorType() {
        return "STANDARD";
    }
}