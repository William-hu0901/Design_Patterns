package org.daodao.patterns.strategy;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentServiceTest {
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(PaymentServiceTest.class);

    @Test
    public void testStandardFeeCalculation() {
        logger.info("Testing standard fee calculation strategy");
        
        FeeCalculationStrategy strategy = new StandardFeeStrategy();
        BigDecimal amount = new BigDecimal("100.00");
        
        BigDecimal fee = strategy.calculateFee(amount);
        
        // Standard: 2.9% of 100 = 2.90, which is above min fee of 0.50
        assertEquals(new BigDecimal("2.90"), fee, "Standard fee for $100 should be $2.90");
        logger.info("Standard fee for $100: ${}", fee);
    }

    @Test
    public void testStandardFeeWithSmallAmount() {
        logger.info("Testing standard fee calculation with small amount");
        
        FeeCalculationStrategy strategy = new StandardFeeStrategy();
        BigDecimal amount = new BigDecimal("10.00");
        
        BigDecimal fee = strategy.calculateFee(amount);
        
        // Standard: 2.9% of 10 = 0.29, but minimum fee is 0.50
        assertEquals(new BigDecimal("0.50"), fee, "Standard fee for small amount should be minimum fee $0.50");
        logger.info("Standard fee for $10: ${}", fee);
    }

    @Test
    public void testPremiumFeeCalculation() {
        logger.info("Testing premium fee calculation strategy");
        
        FeeCalculationStrategy strategy = new PremiumFeeStrategy();
        BigDecimal amount = new BigDecimal("100.00");
        
        BigDecimal fee = strategy.calculateFee(amount);
        
        // Premium: 1.9% of 100 = 1.90, which is above min fee of 0.25
        assertEquals(new BigDecimal("1.90"), fee, "Premium fee for $100 should be $1.90");
        logger.info("Premium fee for $100: ${}", fee);
    }

    @Test
    public void testPremiumFeeWithLargeAmount() {
        logger.info("Testing premium fee calculation with large amount");
        
        FeeCalculationStrategy strategy = new PremiumFeeStrategy();
        BigDecimal amount = new BigDecimal("5000.00");
        
        BigDecimal fee = strategy.calculateFee(amount);
        
        // Premium: 1.9% of 5000 = 95.00, but max fee is capped at 50.00
        assertEquals(new BigDecimal("50.00"), fee, "Premium fee should be capped at $50.00");
        logger.info("Premium fee for $5000 (capped): ${}", fee);
    }

    @Test
    public void testZeroFeeCalculation() {
        logger.info("Testing zero fee calculation strategy");
        
        FeeCalculationStrategy strategy = new ZeroFeeStrategy();
        BigDecimal amount = new BigDecimal("1000.00");
        
        BigDecimal fee = strategy.calculateFee(amount);
        
        assertEquals(BigDecimal.ZERO, fee, "Zero fee should always return $0.00");
        logger.info("Zero fee for $1000: ${}", fee);
    }

    @Test
    public void testPaymentWithStandardStrategy() {
        logger.info("Testing payment processing with standard fee strategy");
        
        StrategyPaymentService service = new StrategyPaymentService(new StandardFeeStrategy());
        BigDecimal amount = new BigDecimal("200.00");
        
        StrategyPaymentService.PaymentResult result = service.processPayment("TXN001", amount);
        
        assertNotNull(result, "Payment result should not be null");
        assertEquals("TXN001", result.getTransactionId(), "Transaction ID should match");
        assertEquals(amount, result.getOriginalAmount(), "Original amount should match");
        
        // Standard fee: 2.9% of 200 = 5.80
        assertEquals(new BigDecimal("5.80"), result.getFee(), "Fee should be calculated by standard strategy");
        assertEquals(new BigDecimal("205.80"), result.getTotalAmount(), "Total should be amount + fee");
        logger.info("Payment with standard strategy - Original: ${}, Fee: ${}, Total: ${}", 
                   result.getOriginalAmount(), result.getFee(), result.getTotalAmount());
    }

    @Test
    public void testPaymentWithPremiumStrategy() {
        logger.info("Testing payment processing with premium fee strategy");
        
        StrategyPaymentService service = new StrategyPaymentService(new PremiumFeeStrategy());
        BigDecimal amount = new BigDecimal("200.00");
        
        StrategyPaymentService.PaymentResult result = service.processPayment("TXN002", amount);
        
        assertNotNull(result, "Payment result should not be null");
        assertEquals("TXN002", result.getTransactionId(), "Transaction ID should match");
        
        // Premium fee: 1.9% of 200 = 3.80
        assertEquals(new BigDecimal("3.80"), result.getFee(), "Fee should be calculated by premium strategy");
        assertEquals(new BigDecimal("203.80"), result.getTotalAmount(), "Total should be amount + fee");
        logger.info("Payment with premium strategy - Original: ${}, Fee: ${}, Total: ${}", 
                   result.getOriginalAmount(), result.getFee(), result.getTotalAmount());
    }

    @Test
    public void testStrategySwitching() {
        logger.info("Testing strategy switching in payment service");
        
        StrategyPaymentService service = new StrategyPaymentService(new StandardFeeStrategy());
        BigDecimal amount = new BigDecimal("100.00");
        
        // Process with standard strategy
        StrategyPaymentService.PaymentResult result1 = service.processPayment("TXN003", amount);
        BigDecimal standardFee = result1.getFee();
        
        // Switch to premium strategy
        service.setFeeStrategy(new PremiumFeeStrategy());
        
        // Process with premium strategy
        StrategyPaymentService.PaymentResult result2 = service.processPayment("TXN004", amount);
        BigDecimal premiumFee = result2.getFee();
        
        // Verify fees are different
        assertNotEquals(standardFee, premiumFee, "Standard and premium fees should be different");
        assertTrue(standardFee.compareTo(premiumFee) > 0, "Standard fee should be higher than premium fee");
        logger.info("Strategy switching verified - Standard fee: ${}, Premium fee: ${}", standardFee, premiumFee);
    }

    @Test
    public void testInvalidAmountInFeeCalculation() {
        logger.info("Testing fee calculation with invalid amount");
        
        FeeCalculationStrategy strategy = new StandardFeeStrategy();
        
        // Test with negative amount
        IllegalArgumentException exception1 = assertThrows(IllegalArgumentException.class, () -> {
            strategy.calculateFee(new BigDecimal("-50.00"));
        });
        assertTrue(exception1.getMessage().contains("positive"), "Exception should indicate amount must be positive");
        
        // Test with zero amount
        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> {
            strategy.calculateFee(BigDecimal.ZERO);
        });
        assertTrue(exception2.getMessage().contains("positive"), "Exception should indicate amount must be positive");
        
        logger.info("Invalid amount validation working correctly");
    }
}