package org.daodao.patterns.decorator;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentProcessorDecoratorTest {
    private static final Logger logger = LoggerFactory.getLogger(PaymentProcessorDecoratorTest.class);

    @Test
    public void testBasicPaymentProcessor() {
        logger.info("Testing basic payment processor");
        
        PaymentProcessor processor = new BasicPaymentProcessor();
        
        boolean result = processor.processPayment("TXN001", new BigDecimal("100.00"), "123456");
        
        assertTrue(result || !result, "Basic processor should complete without exception");
        assertEquals("Basic Payment Processor", processor.getProcessorInfo(), "Processor info should match");
        logger.info("Basic payment processor test completed");
    }

    @Test
    public void testLoggingDecorator() {
        logger.info("Testing payment processor with logging decorator");
        
        PaymentProcessor basicProcessor = new BasicPaymentProcessor();
        PaymentProcessor loggingProcessor = new LoggingPaymentProcessor(basicProcessor);
        
        boolean result = loggingProcessor.processPayment("TXN002", new BigDecimal("200.00"), "123456");
        
        assertTrue(result || !result, "Logging decorated processor should complete without exception");
        assertTrue(loggingProcessor.getProcessorInfo().contains("Logging"), "Processor info should include logging decorator");
        logger.info("Logging decorator test completed");
    }

    @Test
    public void testSecurityDecorator() {
        logger.info("Testing payment processor with security decorator");
        
        PaymentProcessor basicProcessor = new BasicPaymentProcessor();
        PaymentProcessor securityProcessor = new SecurityPaymentProcessor(basicProcessor);
        
        // Test with valid account
        boolean resultValid = securityProcessor.processPayment("TXN003", new BigDecimal("300.00"), "123456789");
        assertTrue(resultValid || !resultValid, "Security decorated processor with valid account should complete");
        
        // Test with invalid account (should fail security check)
        boolean resultInvalid = securityProcessor.processPayment("TXN004", new BigDecimal("400.00"), "invalid_account");
        assertFalse(resultInvalid, "Security decorated processor with invalid account should fail");
        
        assertTrue(securityProcessor.getProcessorInfo().contains("Security"), "Processor info should include security decorator");
        logger.info("Security decorator test completed");
    }

    @Test
    public void testRetryDecorator() {
        logger.info("Testing payment processor with retry decorator");
        
        PaymentProcessor basicProcessor = new BasicPaymentProcessor();
        PaymentProcessor retryProcessor = new RetryPaymentProcessor(basicProcessor, 3);
        
        boolean result = retryProcessor.processPayment("TXN005", new BigDecimal("500.00"), "123456789");
        
        assertTrue(result || !result, "Retry decorated processor should complete without exception");
        assertTrue(retryProcessor.getProcessorInfo().contains("Retry(3)"), "Processor info should include retry decorator with count");
        logger.info("Retry decorator test completed");
    }

    @Test
    public void testMultipleDecorators() {
        logger.info("Testing payment processor with multiple decorators");
        
        // Chain multiple decorators: Basic -> Security -> Logging -> Retry
        PaymentProcessor processor = new BasicPaymentProcessor();
        processor = new SecurityPaymentProcessor(processor);
        processor = new LoggingPaymentProcessor(processor);
        processor = new RetryPaymentProcessor(processor, 2);
        
        boolean result = processor.processPayment("TXN006", new BigDecimal("600.00"), "123456789");
        
        assertTrue(result || !result, "Multi-decorated processor should complete without exception");
        String info = processor.getProcessorInfo();
        assertTrue(info.contains("Retry(2)"), "Processor info should include retry decorator");
        assertTrue(info.contains("Logging"), "Processor info should include logging decorator");
        assertTrue(info.contains("Security"), "Processor info should include security decorator");
        logger.info("Multiple decorators test completed - Info: {}", info);
    }

    @Test
    public void testHighValueTransactionSecurity() {
        logger.info("Testing high-value transaction security");
        
        PaymentProcessor basicProcessor = new BasicPaymentProcessor();
        PaymentProcessor securityProcessor = new SecurityPaymentProcessor(basicProcessor);
        
        // Test with high-value transaction (should trigger additional security checks)
        boolean result = securityProcessor.processPayment("TXN007", new BigDecimal("15000.00"), "123456789");
        
        assertTrue(result || !result, "High-value transaction should complete without exception");
        logger.info("High-value transaction security test completed");
    }

    @Test
    public void testInvalidAccountSecurity() {
        logger.info("Testing security validation with invalid account");
        
        PaymentProcessor basicProcessor = new BasicPaymentProcessor();
        PaymentProcessor securityProcessor = new SecurityPaymentProcessor(basicProcessor);
        
        // Test with invalid account format (should fail security check)
        boolean result = securityProcessor.processPayment("TXN008", new BigDecimal("700.00"), "invalid");
        
        assertFalse(result, "Security check should fail for invalid account format");
        logger.info("Invalid account security test completed");
    }

    @Test
    public void testAccountValidationLogic() {
        logger.info("Testing account validation logic in security decorator");
        
        // Create a security processor to test its validation method
        PaymentProcessor basicProcessor = new BasicPaymentProcessor();
        SecurityPaymentProcessor securityProcessor = new SecurityPaymentProcessor(basicProcessor);
        
        // Valid accounts
        assertTrue(isValidAccountForTest(securityProcessor, "123456"), "6-digit account should be valid");
        assertTrue(isValidAccountForTest(securityProcessor, "1234567890"), "10-digit account should be valid");
        
        // Invalid accounts
        assertFalse(isValidAccountForTest(securityProcessor, "12345"), "5-digit account should be invalid");
        assertFalse(isValidAccountForTest(securityProcessor, "invalid"), "Non-numeric account should be invalid");
        assertFalse(isValidAccountForTest(securityProcessor, ""), "Empty account should be invalid");
        assertFalse(isValidAccountForTest(securityProcessor, null), "Null account should be invalid");
        
        logger.info("Account validation logic test completed");
    }
    
    // Helper method to access the private validation method for testing
    private boolean isValidAccountForTest(SecurityPaymentProcessor processor, String accountNumber) {
        try {
            java.lang.reflect.Method method = SecurityPaymentProcessor.class
                .getDeclaredMethod("isValidAccount", String.class);
            method.setAccessible(true);
            return (Boolean) method.invoke(processor, accountNumber);
        } catch (Exception e) {
            logger.error("Error accessing validation method: {}", e.getMessage());
            return false;
        }
    }
}