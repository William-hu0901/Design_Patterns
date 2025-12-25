package org.daodao.patterns.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class ModernPaymentGatewayAdapter implements PaymentGateway {
    private static final Logger logger = LoggerFactory.getLogger(ModernPaymentGatewayAdapter.class);
    private ModernPaymentGateway modernGateway;

    public ModernPaymentGatewayAdapter(ModernPaymentGateway modernGateway) {
        this.modernGateway = modernGateway;
    }

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String cardNumber, String cardHolderName) {
        logger.info("Adapter converting payment request for modern gateway - Transaction: {}", transactionId);
        
        // Call the modern gateway method with appropriate parameter mapping
        boolean result = modernGateway.executeTransaction(transactionId, amount, cardNumber, cardHolderName);
        
        logger.info("Adapter converted result - Transaction: {}, Success: {}", transactionId, result);
        
        return result;
    }

    @Override
    public String getGatewayName() {
        return "Modern Payment Gateway Adapter (" + modernGateway.getName() + ")";
    }
}