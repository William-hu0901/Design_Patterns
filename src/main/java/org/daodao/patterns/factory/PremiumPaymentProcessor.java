package org.daodao.patterns.factory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class PremiumPaymentProcessor extends PaymentProcessor {
    private static final Logger logger = LoggerFactory.getLogger(PremiumPaymentProcessor.class);

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        validatePayment(amount); // Validate before processing
        
        logger.info("Processing premium payment - Transaction: {}, Amount: {}, Account: {}", 
                   transactionId, amount, accountNumber);
        
        try {
            // Simulate premium payment processing with higher success rate
            boolean success = Math.random() > 0.05; // 95% success rate
            Thread.sleep(100); // Simulate processing time
            
            if (success) {
                logger.info("Premium payment processed successfully - Transaction: {}", transactionId);
                return true;
            } else {
                logger.warn("Premium payment failed - Transaction: {}", transactionId);
                return false;
            }
        } catch (Exception e) {
            logger.error("Error processing premium payment: {}", e.getMessage());
            return false;
        }
    }

    @Override
    public String getProcessorType() {
        return "PREMIUM";
    }
}