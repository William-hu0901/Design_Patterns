package org.daodao.patterns.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardFeeStrategy implements FeeCalculationStrategy {
    private static final Logger logger = LoggerFactory.getLogger(StandardFeeStrategy.class);
    private static final BigDecimal FEE_PERCENTAGE = new BigDecimal("0.029"); // 2.9% fee
    private static final BigDecimal MIN_FEE = new BigDecimal("0.50"); // Minimum $0.50 fee

    @Override
    public BigDecimal calculateFee(BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Invalid transaction amount for fee calculation: {}", transactionAmount);
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        BigDecimal calculatedFee = transactionAmount.multiply(FEE_PERCENTAGE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal finalFee = calculatedFee.max(MIN_FEE);
        
        logger.info("Standard fee calculated - Amount: {}, Calculated: {}, Final: {}", 
                   transactionAmount, calculatedFee, finalFee);
        
        return finalFee;
    }
}