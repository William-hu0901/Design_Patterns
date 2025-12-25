package org.daodao.patterns.decorator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class LoggingPaymentProcessor extends PaymentProcessorDecorator {
    private static final Logger logger = LoggerFactory.getLogger(LoggingPaymentProcessor.class);

    public LoggingPaymentProcessor(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        logger.info("LOGGING DECORATOR: Starting payment processing - Transaction: {}, Amount: {}", transactionId, amount);
        
        long startTime = System.currentTimeMillis();
        boolean result = super.processPayment(transactionId, amount, accountNumber);
        long endTime = System.currentTimeMillis();
        
        logger.info("LOGGING DECORATOR: Payment processing completed - Transaction: {}, Result: {}, Duration: {}ms", 
                   transactionId, result, (endTime - startTime));
        
        return result;
    }

    @Override
    public String getProcessorInfo() {
        return "Logging -> " + super.getProcessorInfo();
    }
}