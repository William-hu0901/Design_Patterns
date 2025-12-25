package org.daodao.patterns.decorator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class RetryPaymentProcessor extends PaymentProcessorDecorator {
    private static final Logger logger = LoggerFactory.getLogger(RetryPaymentProcessor.class);
    private int maxRetries;

    public RetryPaymentProcessor(PaymentProcessor processor, int maxRetries) {
        super(processor);
        this.maxRetries = maxRetries;
    }

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        logger.info("RETRY DECORATOR: Processing payment with retry logic - Transaction: {}, Max Retries: {}", transactionId, maxRetries);
        
        int attempts = 0;
        boolean success = false;
        
        while (attempts < maxRetries) {
            attempts++;
            logger.info("RETRY DECORATOR: Attempt {} of {} - Transaction: {}", attempts, maxRetries, transactionId);
            
            success = super.processPayment(transactionId, amount, accountNumber);
            
            if (success) {
                logger.info("RETRY DECORATOR: Payment successful on attempt {} - Transaction: {}", attempts, transactionId);
                break;
            } else if (attempts < maxRetries) {
                logger.warn("RETRY DECORATOR: Payment failed on attempt {}, retrying... - Transaction: {}", attempts, transactionId);
                try {
                    Thread.sleep(100); // Wait before retry
                } catch (InterruptedException e) {
                    logger.error("RETRY DECORATOR: Interrupted during retry wait - Transaction: {}", transactionId);
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        
        if (!success) {
            logger.error("RETRY DECORATOR: Payment failed after {} attempts - Transaction: {}", maxRetries, transactionId);
        }
        
        return success;
    }

    @Override
    public String getProcessorInfo() {
        return "Retry(" + maxRetries + ") -> " + super.getProcessorInfo();
    }
}