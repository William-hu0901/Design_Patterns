package org.daodao.patterns.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Strategy Pattern Implementation
 * Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
 * In financial systems, it's useful for implementing different fee calculation strategies or risk assessment methods.
 */
public interface FeeCalculationStrategy {
    BigDecimal calculateFee(BigDecimal transactionAmount);
}