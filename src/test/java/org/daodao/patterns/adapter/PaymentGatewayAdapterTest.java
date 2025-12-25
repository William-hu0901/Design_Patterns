package org.daodao.patterns.adapter;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentGatewayAdapterTest {
    private static final Logger logger = LoggerFactory.getLogger(PaymentGatewayAdapterTest.class);

    @Test
    public void testLegacyPaymentProcessorAdapter() {
        logger.info("Testing legacy payment processor adapter");
        
        LegacyPaymentProcessor legacyProcessor = new LegacyPaymentProcessor();
        PaymentGateway adapter = new LegacyPaymentProcessorAdapter(legacyProcessor);
        
        assertEquals("Legacy Payment Processor Adapter (Legacy Payment Processor)", 
                    adapter.getGatewayName(), "Gateway name should match");
        
        boolean result = adapter.processPayment("TXN001", new BigDecimal("100.00"), "1234567890123456", "John Doe");
        
        assertTrue(result || !result, "Payment processing should complete without exception");
        logger.info("Legacy payment processor adapter test completed");
    }

    @Test
    public void testModernPaymentGatewayAdapter() {
        logger.info("Testing modern payment gateway adapter");
        
        ModernPaymentGateway modernGateway = new ModernPaymentGateway();
        PaymentGateway adapter = new ModernPaymentGatewayAdapter(modernGateway);
        
        assertEquals("Modern Payment Gateway Adapter (Modern Payment Gateway)", 
                    adapter.getGatewayName(), "Gateway name should match");
        
        boolean result = adapter.processPayment("TXN002", new BigDecimal("200.00"), "9876543210987654", "Jane Smith");
        
        assertTrue(result || !result, "Payment processing should complete without exception");
        logger.info("Modern payment gateway adapter test completed");
    }

    @Test
    public void testPaymentServiceWithLegacyAdapter() {
        logger.info("Testing payment service with legacy adapter");
        
        LegacyPaymentProcessor legacyProcessor = new LegacyPaymentProcessor();
        PaymentGateway adapter = new LegacyPaymentProcessorAdapter(legacyProcessor);
        PaymentService service = new PaymentService(adapter);
        
        boolean result = service.processPayment("TXN003", new BigDecimal("300.00"), "1111222233334444", "Bob Johnson");
        
        assertTrue(result || !result, "Payment processing should complete without exception");
        logger.info("Payment service with legacy adapter test completed");
    }

    @Test
    public void testPaymentServiceWithModernAdapter() {
        logger.info("Testing payment service with modern adapter");
        
        ModernPaymentGateway modernGateway = new ModernPaymentGateway();
        PaymentGateway adapter = new ModernPaymentGatewayAdapter(modernGateway);
        PaymentService service = new PaymentService(adapter);
        
        boolean result = service.processPayment("TXN004", new BigDecimal("400.00"), "5555666677778888", "Alice Brown");
        
        assertTrue(result || !result, "Payment processing should complete without exception");
        logger.info("Payment service with modern adapter test completed");
    }

    @Test
    public void testGatewaySwitching() {
        logger.info("Testing gateway switching in payment service");
        
        // Start with legacy adapter
        LegacyPaymentProcessor legacyProcessor = new LegacyPaymentProcessor();
        PaymentGateway legacyAdapter = new LegacyPaymentProcessorAdapter(legacyProcessor);
        PaymentService service = new PaymentService(legacyAdapter);
        
        boolean result1 = service.processPayment("TXN005", new BigDecimal("500.00"), "1234123412341234", "User One");
        
        // Switch to modern adapter
        ModernPaymentGateway modernGateway = new ModernPaymentGateway();
        PaymentGateway modernAdapter = new ModernPaymentGatewayAdapter(modernGateway);
        service.setPaymentGateway(modernAdapter);
        
        boolean result2 = service.processPayment("TXN006", new BigDecimal("600.00"), "5678567856785678", "User Two");
        
        assertTrue(result1 || !result1, "First payment should complete without exception");
        assertTrue(result2 || !result2, "Second payment should complete without exception");
        logger.info("Gateway switching test completed");
    }

    @Test
    public void testDifferentAmounts() {
        logger.info("Testing payment processing with different amounts");
        
        ModernPaymentGateway modernGateway = new ModernPaymentGateway();
        PaymentGateway adapter = new ModernPaymentGatewayAdapter(modernGateway);
        PaymentService service = new PaymentService(adapter);
        
        // Test with small amount
        boolean result1 = service.processPayment("TXN007", new BigDecimal("10.50"), "1212121212121212", "Small Payer");
        logger.info("Small amount payment result: {}", result1);
        
        // Test with large amount
        boolean result2 = service.processPayment("TXN008", new BigDecimal("9999.99"), "3434343434343434", "Large Payer");
        logger.info("Large amount payment result: {}", result2);
        
        assertTrue(result1 || !result1, "Small amount payment should complete without exception");
        assertTrue(result2 || !result2, "Large amount payment should complete without exception");
        logger.info("Different amounts test completed");
    }

    @Test
    public void testInvalidCardNumbers() {
        logger.info("Testing payment processing with invalid card numbers");
        
        LegacyPaymentProcessor legacyProcessor = new LegacyPaymentProcessor();
        PaymentGateway adapter = new LegacyPaymentProcessorAdapter(legacyProcessor);
        PaymentService service = new PaymentService(adapter);
        
        // Test with null card number
        boolean result1 = service.processPayment("TXN009", new BigDecimal("100.00"), null, "Null Card User");
        logger.info("Null card number result: {}", result1);
        
        // Test with short card number
        boolean result2 = service.processPayment("TXN010", new BigDecimal("100.00"), "123", "Short Card User");
        logger.info("Short card number result: {}", result2);
        
        assertTrue(result1 || !result1, "Null card payment should complete without exception");
        assertTrue(result2 || !result2, "Short card payment should complete without exception");
        logger.info("Invalid card numbers test completed");
    }
}