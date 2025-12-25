package org.daodao.patterns.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class ZeroFeeStrategy implements FeeCalculationStrategy {
    private static final Logger logger = LoggerFactory.getLogger(ZeroFeeStrategy.class);

    @Override
    public BigDecimal calculateFee(BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Invalid transaction amount for zero fee calculation: {}", transactionAmount);
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        logger.info("Zero fee calculated for amount: {}", transactionAmount);
        return BigDecimal.ZERO;
    }
}