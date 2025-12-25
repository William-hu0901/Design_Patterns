package org.daodao.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class NotificationService implements PaymentObserver {
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @Override
    public void onPaymentStatusChanged(String transactionId, String status, BigDecimal amount) {
        logger.info("Notification service notified - Transaction: {}, Status: {}, Amount: {}", 
                   transactionId, status, amount);
        
        String message;
        if ("SUCCESS".equals(status)) {
            message = String.format("Payment successful! Transaction ID: %s, Amount: $%.2f", transactionId, amount);
            logger.info("Sending success notification: {}", message);
        } else {
            message = String.format("Payment failed! Transaction ID: %s, Amount: $%.2f", transactionId, amount);
            logger.info("Sending failure notification: {}", message);
        }
        
        // Simulate sending notification
        simulateNotification(message);
    }
    
    private void simulateNotification(String message) {
        logger.info("Notification sent: {}", message);
    }
}