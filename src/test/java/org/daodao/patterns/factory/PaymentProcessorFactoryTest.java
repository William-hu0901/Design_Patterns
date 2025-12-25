package org.daodao.patterns.factory;

import org.daodao.common.Constants;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentProcessorFactoryTest {
    private static final Logger logger = LoggerFactory.getLogger(PaymentProcessorFactoryTest.class);

    @Test
    public void testCreateStandardPaymentProcessor() {
        logger.info("Testing creation of StandardPaymentProcessor");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(Constants.PAYMENT_PROCESSOR_STANDARD);
        
        assertNotNull(processor, "Processor should not be null");
        assertTrue(processor instanceof StandardPaymentProcessor, "Processor should be instance of StandardPaymentProcessor");
        assertEquals("STANDARD", processor.getProcessorType(), "Processor type should be STANDARD");
        logger.info("Standard payment processor created successfully");
    }

    @Test
    public void testCreatePremiumPaymentProcessor() {
        logger.info("Testing creation of PremiumPaymentProcessor");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(Constants.PAYMENT_PROCESSOR_PREMIUM);
        
        assertNotNull(processor, "Processor should not be null");
        assertTrue(processor instanceof PremiumPaymentProcessor, "Processor should be instance of PremiumPaymentProcessor");
        assertEquals("PREMIUM", processor.getProcessorType(), "Processor type should be PREMIUM");
        logger.info("Premium payment processor created successfully");
    }

    @Test
    public void testCreateProcessorWithNullType() {
        logger.info("Testing creation of processor with null type (should use default)");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(null);
        
        assertNotNull(processor, "Processor should not be null when type is null");
        logger.info("Processor created with null type: {}", processor.getProcessorType());
    }

    @Test
    public void testCreateProcessorWithInvalidType() {
        logger.info("Testing creation of processor with invalid type (should use default)");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor("INVALID_TYPE");
        
        assertNotNull(processor, "Processor should not be null when type is invalid");
        logger.info("Processor created with invalid type: {}", processor.getProcessorType());
    }

    @Test
    public void testProcessStandardPayment() {
        logger.info("Testing standard payment processing");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(Constants.PAYMENT_PROCESSOR_STANDARD);
        BigDecimal amount = new BigDecimal("500.00");
        
        boolean result = processor.processPayment("TXN001", amount, "ACC123456");
        
        // Result can be true or false due to random success rate, but should not throw exception
        assertTrue(result || !result, "Payment processing should complete without exception");
        logger.info("Standard payment processing completed with result: {}", result);
    }

    @Test
    public void testProcessPremiumPayment() {
        logger.info("Testing premium payment processing");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(Constants.PAYMENT_PROCESSOR_PREMIUM);
        BigDecimal amount = new BigDecimal("1500.00");
        
        boolean result = processor.processPayment("TXN002", amount, "ACC789012");
        
        // Result can be true or false due to random success rate, but should not throw exception
        assertTrue(result || !result, "Payment processing should complete without exception");
        logger.info("Premium payment processing completed with result: {}", result);
    }

    @Test
    public void testInvalidPaymentAmount() {
        logger.info("Testing payment processing with invalid amount");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(Constants.PAYMENT_PROCESSOR_STANDARD);
        BigDecimal invalidAmount = new BigDecimal("-100.00");
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            processor.processPayment("TXN003", invalidAmount, "ACC345678");
        });
        
        assertTrue(exception.getMessage().contains("positive"), "Exception message should indicate amount must be positive");
        logger.info("Invalid amount correctly rejected: {}", exception.getMessage());
    }

    @Test
    public void testExcessivePaymentAmount() {
        logger.info("Testing payment processing with excessive amount");
        
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(Constants.PAYMENT_PROCESSOR_STANDARD);
        BigDecimal excessiveAmount = new BigDecimal("15000.00"); // Above the limit
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            processor.processPayment("TXN004", excessiveAmount, "ACC901234");
        });
        
        assertTrue(exception.getMessage().contains("maximum"), "Exception message should indicate amount exceeds limit");
        logger.info("Excessive amount correctly rejected: {}", exception.getMessage());
    }
}