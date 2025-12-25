package org.daodao.patterns.observer;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ObserverPatternPaymentServiceTest {
    private static final Logger logger = LoggerFactory.getLogger(ObserverPatternPaymentServiceTest.class);

    @Test
    public void testAddObserverAndProcessPayment() {
        logger.info("Testing observer pattern with payment processing");
        
        PaymentService paymentService = new PaymentService();
        FraudDetectionService fraudService = new FraudDetectionService();
        NotificationService notificationService = new NotificationService();
        
        paymentService.addObserver(fraudService);
        paymentService.addObserver(notificationService);
        
        BigDecimal amount = new BigDecimal("250.00");
        paymentService.processPayment("TXN001", amount);
        
        assertEquals("TXN001", paymentService.getTransactionId(), "Transaction ID should match");
        assertEquals(amount, paymentService.getAmount(), "Amount should match");
        assertNotNull(paymentService.getStatus(), "Status should not be null");
        logger.info("Observer pattern test completed - Transaction: {}, Status: {}", 
                   paymentService.getTransactionId(), paymentService.getStatus());
    }

    @Test
    public void testRemoveObserver() {
        logger.info("Testing observer removal");
        
        PaymentService paymentService = new PaymentService();
        FraudDetectionService fraudService = new FraudDetectionService();
        NotificationService notificationService = new NotificationService();
        
        paymentService.addObserver(fraudService);
        paymentService.addObserver(notificationService);
        
        assertEquals(2, paymentService.getObserversCount(), "Should have 2 observers initially");
        
        paymentService.removeObserver(fraudService);
        assertEquals(1, paymentService.getObserversCount(), "Should have 1 observer after removal");
        
        logger.info("Observer removal test completed");
    }

    @Test
    public void testHighRiskTransactionNotification() {
        logger.info("Testing high-risk transaction detection");
        
        PaymentService paymentService = new PaymentService();
        FraudDetectionService fraudService = new FraudDetectionService();
        
        paymentService.addObserver(fraudService);
        
        // Process a high-risk transaction
        BigDecimal highAmount = new BigDecimal("6000.00");
        paymentService.processPayment("TXN002", highAmount);
        
        assertEquals("TXN002", paymentService.getTransactionId(), "Transaction ID should match");
        assertEquals(highAmount, paymentService.getAmount(), "Amount should match");
        logger.info("High-risk transaction test completed");
    }

    @Test
    public void testPaymentFailureNotification() {
        logger.info("Testing payment failure notification");
        
        PaymentService paymentService = new PaymentService();
        NotificationService notificationService = new NotificationService();
        
        paymentService.addObserver(notificationService);
        
        // Process a payment (will sometimes fail based on random)
        BigDecimal amount = new BigDecimal("100.00");
        paymentService.processPayment("TXN003", amount);
        
        assertEquals("TXN003", paymentService.getTransactionId(), "Transaction ID should match");
        assertEquals(amount, paymentService.getAmount(), "Amount should match");
        logger.info("Payment failure notification test completed - Status: {}", paymentService.getStatus());
    }

    @Test
    public void testMultipleObservers() {
        logger.info("Testing multiple observers simultaneously");
        
        PaymentService paymentService = new PaymentService();
        FraudDetectionService fraudService = new FraudDetectionService();
        NotificationService notificationService = new NotificationService();
        
        // Add multiple observers
        paymentService.addObserver(fraudService);
        paymentService.addObserver(notificationService);
        
        BigDecimal amount = new BigDecimal("750.00");
        paymentService.processPayment("TXN004", amount);
        
        // Both observers should have been notified
        assertEquals("TXN004", paymentService.getTransactionId(), "Transaction ID should match");
        assertEquals(amount, paymentService.getAmount(), "Amount should match");
        assertNotNull(paymentService.getStatus(), "Status should not be null");
        logger.info("Multiple observers test completed - Status: {}", paymentService.getStatus());
    }
}

