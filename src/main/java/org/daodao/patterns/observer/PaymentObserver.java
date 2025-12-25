package org.daodao.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern Implementation
 * Defines a one-to-many dependency between objects so that when one object changes state,
 * all its dependents are notified automatically.
 * In financial systems, it's useful for notifying multiple services when a payment status changes.
 */
public interface PaymentObserver {
    void onPaymentStatusChanged(String transactionId, String status, BigDecimal amount);
}