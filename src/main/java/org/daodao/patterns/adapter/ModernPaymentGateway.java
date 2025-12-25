package org.daodao.patterns.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class ModernPaymentGateway {
    private static final Logger logger = LoggerFactory.getLogger(ModernPaymentGateway.class);

    public boolean executeTransaction(String id, BigDecimal value, String cardInfo, String holder) {
        logger.info("Modern Payment Gateway processing - ID: {}, Value: {}, Card: {}, Holder: {}", 
                   id, value, maskCardNumber(cardInfo), holder);
        
        // Simulate transaction processing
        boolean success = Math.random() > 0.1; // 90% success rate
        
        if (success) {
            logger.info("Modern Payment Gateway transaction successful - ID: {}", id);
        } else {
            logger.warn("Modern Payment Gateway transaction failed - ID: {}", id);
        }
        
        return success;
    }

    public String getName() {
        return "Modern Payment Gateway";
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        return "****" + cardNumber.substring(cardNumber.length() - 4);
    }
}