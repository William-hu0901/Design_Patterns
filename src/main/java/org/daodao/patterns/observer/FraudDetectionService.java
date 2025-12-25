package org.daodao.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class FraudDetectionService implements PaymentObserver {
    private static final Logger logger = LoggerFactory.getLogger(FraudDetectionService.class);

    @Override
    public void onPaymentStatusChanged(String transactionId, String status, BigDecimal amount) {
        logger.info("Fraud detection service notified - Transaction: {}, Status: {}, Amount: {}", 
                   transactionId, status, amount);
        
        // Simple fraud detection logic
        if (amount.compareTo(new BigDecimal("5000.00")) > 0) {
            logger.warn("HIGH RISK TRANSACTION DETECTED - Transaction: {}, Amount: {}", transactionId, amount);
        } else if (status.equals("FAILED")) {
            logger.info("Payment failed - Transaction: {}, Amount: {}", transactionId, amount);
        } else {
            logger.info("Normal transaction processed - Transaction: {}, Amount: {}", transactionId, amount);
        }
    }
}