package org.daodao.patterns.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Adapter Pattern Implementation
 * Allows objects with incompatible interfaces to work together.
 * In financial systems, it's useful for integrating different payment gateways or external services.
 */
public interface PaymentGateway {
    boolean processPayment(String transactionId, BigDecimal amount, String cardNumber, String cardHolderName);
    String getGatewayName();
}