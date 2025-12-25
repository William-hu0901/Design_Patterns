package org.daodao.patterns.singleton;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentConfigManagerTest {
    private static final Logger logger = LoggerFactory.getLogger(PaymentConfigManagerTest.class);

    @Test
    public void testSingletonInstance() {
        logger.info("Testing singleton instance creation");
        
        PaymentConfigManager instance1 = PaymentConfigManager.getInstance();
        PaymentConfigManager instance2 = PaymentConfigManager.getInstance();
        
        // Verify that both references point to the same instance
        assertSame(instance1, instance2, "Both instances should be the same");
        logger.info("Singleton pattern verified: both instances are identical");
    }

    @Test
    public void testConfigurationProperties() {
        logger.info("Testing configuration properties loading");
        
        PaymentConfigManager configManager = PaymentConfigManager.getInstance();
        
        // Test default payment processor
        String defaultProcessor = configManager.getDefaultPaymentProcessor();
        assertNotNull(defaultProcessor, "Default payment processor should not be null");
        assertEquals("STANDARD", defaultProcessor, "Default payment processor should be STANDARD");
        logger.info("Default payment processor: {}", defaultProcessor);
        
        // Test max payment amount
        double maxAmount = configManager.getMaxPaymentAmount();
        assertTrue(maxAmount > 0, "Max payment amount should be positive");
        assertEquals(10000.00, maxAmount, 0.01, "Max payment amount should be 10000.00");
        logger.info("Max payment amount: {}", maxAmount);
        
        // Test retry limit
        int retryLimit = configManager.getRetryLimit();
        assertTrue(retryLimit > 0, "Retry limit should be positive");
        assertEquals(3, retryLimit, "Retry limit should be 3");
        logger.info("Retry limit: {}", retryLimit);
    }

    @Test
    public void testGetProperty() {
        logger.info("Testing individual property access");
        
        PaymentConfigManager configManager = PaymentConfigManager.getInstance();
        
        String appName = configManager.getProperty("app.name");
        assertNotNull(appName, "App name should not be null");
        assertTrue(appName.contains("Design Patterns"), "App name should contain 'Design Patterns'");
        logger.info("Application name: {}", appName);
        
        String appVersion = configManager.getProperty("app.version");
        assertNotNull(appVersion, "App version should not be null");
        assertEquals("1.0.0", appVersion, "App version should be 1.0.0");
        logger.info("Application version: {}", appVersion);
    }
}