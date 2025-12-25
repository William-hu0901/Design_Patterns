package org.daodao.patterns.factory;

import org.daodao.common.Constants;
import org.daodao.patterns.singleton.PaymentConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Factory class to create different types of payment processors
 */
public class PaymentProcessorFactory {
    private static final Logger logger = LoggerFactory.getLogger(PaymentProcessorFactory.class);

    public static PaymentProcessor createPaymentProcessor(String processorType) {
        String configDefault = PaymentConfigManager.getInstance().getDefaultPaymentProcessor();
        
        if (processorType == null) {
            processorType = configDefault;
            logger.info("Processor type not specified, using default: {}", configDefault);
        }

        switch (processorType.toUpperCase()) {
            case Constants.PAYMENT_PROCESSOR_STANDARD:
                logger.info("Creating StandardPaymentProcessor");
                return new StandardPaymentProcessor();
            case Constants.PAYMENT_PROCESSOR_PREMIUM:
                logger.info("Creating PremiumPaymentProcessor");
                return new PremiumPaymentProcessor();
            default:
                logger.warn("Unknown processor type: {}, using default: {}", processorType, configDefault);
                return createPaymentProcessor(configDefault);
        }
    }
}