package org.daodao.common;

import java.math.BigDecimal;

public class Constants {
    public static final String PAYMENT_PROCESSOR_STANDARD = "STANDARD";
    public static final String PAYMENT_PROCESSOR_PREMIUM = "PREMIUM";
    public static final BigDecimal MAX_PAYMENT_AMOUNT = new BigDecimal("10000.00");
    public static final int PAYMENT_RETRY_LIMIT = 3;
    public static final String PAYMENT_SUCCESS = "SUCCESS";
    public static final String PAYMENT_FAILED = "FAILED";
    public static final String PAYMENT_PENDING = "PENDING";
}