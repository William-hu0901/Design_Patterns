package org.daodao.patterns.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class LegacyPaymentProcessorAdapter implements PaymentGateway {
    private static final Logger logger = LoggerFactory.getLogger(LegacyPaymentProcessorAdapter.class);
    private LegacyPaymentProcessor legacyProcessor;

    public LegacyPaymentProcessorAdapter(LegacyPaymentProcessor legacyProcessor) {
        this.legacyProcessor = legacyProcessor;
    }

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String cardNumber, String cardHolderName) {
        logger.info("Adapter converting payment request for legacy processor - Transaction: {}", transactionId);
        
        // Convert BigDecimal to double
        double amountDouble = amount.doubleValue();
        
        // Call the legacy method (which doesn't need card holder name)
        int result = legacyProcessor.processPayment(transactionId, amountDouble, cardNumber);
        
        boolean success = (result == 1);
        logger.info("Adapter converted result - Transaction: {}, Success: {}", transactionId, success);
        
        return success;
    }

    @Override
    public String getGatewayName() {
        return "Legacy Payment Processor Adapter (" + legacyProcessor.getProcessorName() + ")";
    }
}