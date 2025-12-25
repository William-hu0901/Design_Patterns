package org.daodao.patterns.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class LegacyPaymentProcessor {
    private static final Logger logger = LoggerFactory.getLogger(LegacyPaymentProcessor.class);

    public int processPayment(String transactionId, double amount, String creditCardNumber) {
        logger.info("Legacy Payment Processor processing - Transaction: {}, Amount: {}, Card: {}", 
                   transactionId, amount, maskCardNumber(creditCardNumber));
        
        // Simulate legacy payment processing
        int result = (Math.random() > 0.2) ? 1 : 0; // 80% success rate, returns 1 for success, 0 for failure
        
        if (result == 1) {
            logger.info("Legacy Payment Processor transaction successful - Transaction: {}", transactionId);
        } else {
            logger.warn("Legacy Payment Processor transaction failed - Transaction: {}", transactionId);
        }
        
        return result;
    }

    public String getProcessorName() {
        return "Legacy Payment Processor";
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        return "****" + cardNumber.substring(cardNumber.length() - 4);
    }
}