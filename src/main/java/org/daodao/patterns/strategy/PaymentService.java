package org.daodao.patterns.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class StrategyPaymentService {
    private static final Logger logger = LoggerFactory.getLogger(StrategyPaymentService.class);
    private FeeCalculationStrategy feeStrategy;

    public StrategyPaymentService(FeeCalculationStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
        logger.info("Payment service initialized with strategy: {}", feeStrategy.getClass().getSimpleName());
    }

    public void setFeeStrategy(FeeCalculationStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
        logger.info("Fee strategy updated to: {}", feeStrategy.getClass().getSimpleName());
    }

    public PaymentResult processPayment(String transactionId, BigDecimal amount) {
        try {
            logger.info("Processing payment - Transaction: {}, Amount: {}", transactionId, amount);
            
            BigDecimal fee = feeStrategy.calculateFee(amount);
            BigDecimal totalAmount = amount.add(fee);
            
            // Simulate payment processing
            boolean success = Math.random() > 0.1; // 90% success rate
            
            PaymentResult result = new PaymentResult(
                transactionId, 
                amount, 
                fee, 
                totalAmount, 
                success ? "SUCCESS" : "FAILED"
            );
            
            logger.info("Payment processed - Transaction: {}, Status: {}, Fee: {}, Total: {}", 
                       transactionId, result.getStatus(), result.getFee(), result.getTotalAmount());
            
            return result;
        } catch (Exception e) {
            logger.error("Error processing payment: {}", e.getMessage());
            return new PaymentResult(transactionId, amount, BigDecimal.ZERO, amount, "FAILED");
        }
    }
    
    // Inner class for payment result
    public static class PaymentResult {
        private String transactionId;
        private BigDecimal originalAmount;
        private BigDecimal fee;
        private BigDecimal totalAmount;
        private String status;
        
        public PaymentResult(String transactionId, BigDecimal originalAmount, 
                           BigDecimal fee, BigDecimal totalAmount, String status) {
            this.transactionId = transactionId;
            this.originalAmount = originalAmount;
            this.fee = fee;
            this.totalAmount = totalAmount;
            this.status = status;
        }
        
        // Getters
        public String getTransactionId() { return transactionId; }
        public BigDecimal getOriginalAmount() { return originalAmount; }
        public BigDecimal getFee() { return fee; }
        public BigDecimal getTotalAmount() { return totalAmount; }
        public String getStatus() { return status; }
    }
}