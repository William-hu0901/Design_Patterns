package org.daodao.patterns.factory;

import org.daodao.common.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Factory Pattern Implementation
 * Defines an interface for creating objects but lets subclasses alter the type of objects that will be created.
 * In financial systems, it's useful for creating different types of payment processors based on requirements.
 */
public abstract class PaymentProcessor {
    protected static final Logger logger = LoggerFactory.getLogger(PaymentProcessor.class);
    
    public abstract boolean processPayment(String transactionId, BigDecimal amount, String accountNumber);
    
    public abstract String getProcessorType();
    
    public void validatePayment(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Invalid payment amount: {}", amount);
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        
        if (amount.compareTo(Constants.MAX_PAYMENT_AMOUNT) > 0) {
            logger.error("Payment amount exceeds maximum allowed: {} > {}", amount, Constants.MAX_PAYMENT_AMOUNT);
            throw new IllegalArgumentException("Payment amount exceeds maximum allowed limit");
        }
    }
}