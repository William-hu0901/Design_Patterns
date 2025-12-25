package org.daodao.patterns.decorator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public abstract class PaymentProcessorDecorator implements PaymentProcessor {
    protected static final Logger logger = LoggerFactory.getLogger(PaymentProcessorDecorator.class);
    protected PaymentProcessor processor;

    public PaymentProcessorDecorator(PaymentProcessor processor) {
        this.processor = processor;
    }

    @Override
    public boolean processPayment(String transactionId, BigDecimal amount, String accountNumber) {
        return processor.processPayment(transactionId, amount, accountNumber);
    }

    @Override
    public String getProcessorInfo() {
        return processor.getProcessorInfo();
    }
}