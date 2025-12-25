package org.daodao.patterns.singleton;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton Pattern Implementation
 * Ensures a class has only one instance and provides global access to it.
 * Commonly used for configuration managers, connection pools, and logging services.
 * In financial systems, it's useful for managing shared resources like payment configurations.
 */
public class PaymentConfigManager {
    private static volatile PaymentConfigManager instance;
    private static final Logger logger = LoggerFactory.getLogger(PaymentConfigManager.class);
    private Properties properties;

    private PaymentConfigManager() {
        loadConfiguration();
    }

    public static PaymentConfigManager getInstance() {
        if (instance == null) {
            synchronized (PaymentConfigManager.class) {
                if (instance == null) {
                    instance = new PaymentConfigManager();
                    logger.info("PaymentConfigManager singleton instance created");
                }
            }
        }
        return instance;
    }

    private void loadConfiguration() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                logger.error("Unable to find application.properties file");
                throw new RuntimeException("Configuration file not found");
            }
            properties.load(input);
            logger.info("Payment configuration loaded successfully");
        } catch (IOException e) {
            logger.error("Error loading configuration: {}", e.getMessage());
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public String getDefaultPaymentProcessor() {
        return properties.getProperty("payment.processor.default", "STANDARD");
    }

    public double getMaxPaymentAmount() {
        String amountStr = properties.getProperty("payment.max.amount", "10000.00");
        try {
            return Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            logger.warn("Invalid max payment amount in config, using default: {}", e.getMessage());
            return 10000.00;
        }
    }

    public int getRetryLimit() {
        String retryLimitStr = properties.getProperty("payment.retry.limit", "3");
        try {
            return Integer.parseInt(retryLimitStr);
        } catch (NumberFormatException e) {
            logger.warn("Invalid retry limit in config, using default: {}", e.getMessage());
            return 3;
        }
    }
}