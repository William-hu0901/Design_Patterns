package org.daodao.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);
    private List<PaymentObserver> observers;
    private String transactionId;
    private String status;
    private BigDecimal amount;

    public PaymentService() {
        this.observers = new ArrayList<>();
        logger.info("Payment service initialized with observer pattern");
    }

    public void addObserver(PaymentObserver observer) {
        observers.add(observer);
        logger.info("Added observer: {}", observer.getClass().getSimpleName());
    }

    public void removeObserver(PaymentObserver observer) {
        observers.remove(observer);
        logger.info("Removed observer: {}", observer.getClass().getSimpleName());
    }

    public void processPayment(String transactionId, BigDecimal amount) {
        logger.info("Processing payment - Transaction: {}, Amount: {}", transactionId, amount);
        
        this.transactionId = transactionId;
        this.amount = amount;
        
        // Simulate payment processing
        boolean success = Math.random() > 0.2; // 80% success rate
        this.status = success ? "SUCCESS" : "FAILED";
        
        logger.info("Payment processed - Transaction: {}, Status: {}", transactionId, status);
        
        // Notify all observers
        notifyObservers();
    }

    private void notifyObservers() {
        logger.info("Notifying {} observers about payment status change", observers.size());
        
        for (PaymentObserver observer : observers) {
            try {
                observer.onPaymentStatusChanged(transactionId, status, amount);
            } catch (Exception e) {
                logger.error("Error notifying observer: {}", e.getMessage());
            }
        }
    }

    // Getters for testing
    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getAmount() {
        return amount;
    }
    
    public int getObserversCount() {
        return observers.size();
    }
}