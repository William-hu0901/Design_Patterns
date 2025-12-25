package org.daodao.patterns.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PremiumFeeStrategy implements FeeCalculationStrategy {
    private static final Logger logger = LoggerFactory.getLogger(PremiumFeeStrategy.class);
    private static final BigDecimal FEE_PERCENTAGE = new BigDecimal("0.019"); // 1.9% fee for premium
    private static final BigDecimal MIN_FEE = new BigDecimal("0.25"); // Lower minimum for premium
    private static final BigDecimal MAX_FEE = new BigDecimal("50.00"); // Maximum fee cap

    @Override
    public BigDecimal calculateFee(BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Invalid transaction amount for premium fee calculation: {}", transactionAmount);
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        BigDecimal calculatedFee = transactionAmount.multiply(FEE_PERCENTAGE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal cappedFee = calculatedFee.min(MAX_FEE);
        BigDecimal finalFee = cappedFee.max(MIN_FEE);
        
        logger.info("Premium fee calculated - Amount: {}, Calculated: {}, Capped: {}, Final: {}", 
                   transactionAmount, calculatedFee, cappedFee, finalFee);
        
        return finalFee;
    }
}