package org.daodao.patterns.decorator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Decorator Pattern Implementation
 * Attaches additional responsibilities to an object dynamically.
 * In financial systems, it's useful for adding different security layers, logging, or validation to payment processors.
 */
public interface PaymentProcessor {
    boolean processPayment(String transactionId, BigDecimal amount, String accountNumber);
    String getProcessorInfo();
}