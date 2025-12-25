package org.daodao.patterns.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class PaymentService {
    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);
    private PaymentGateway paymentGateway;

    public PaymentService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
        logger.info("Payment service initialized with gateway: {}", paymentGateway.getGatewayName());
    }

    public void setPaymentGateway(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
        logger.info("Payment gateway updated to: {}", paymentGateway.getGatewayName());
    }

    public boolean processPayment(String transactionId, BigDecimal amount, String cardNumber, String cardHolderName) {
        logger.info("Payment service processing payment - Transaction: {}, Amount: {}, Gateway: {}", 
                   transactionId, amount, paymentGateway.getGatewayName());
        
        try {
            boolean result = paymentGateway.processPayment(transactionId, amount, cardNumber, cardHolderName);
            
            logger.info("Payment service completed - Transaction: {}, Result: {}", transactionId, result);
            return result;
        } catch (Exception e) {
            logger.error("Payment service error - Transaction: {}, Error: {}", transactionId, e.getMessage());
            return false;
        }
    }
}