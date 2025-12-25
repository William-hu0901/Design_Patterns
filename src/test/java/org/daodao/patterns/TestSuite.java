package org.daodao.patterns;

import org.daodao.patterns.adapter.PaymentGatewayAdapterTest;
import org.daodao.patterns.command.CommandProcessorTest;
import org.daodao.patterns.decorator.PaymentProcessorDecoratorTest;
import org.daodao.patterns.factory.PaymentProcessorFactoryTest;
import org.daodao.patterns.singleton.PaymentConfigManagerTest;
import org.daodao.patterns.strategy.PaymentServiceTest;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    PaymentConfigManagerTest.class,
    PaymentProcessorFactoryTest.class,
    org.daodao.patterns.strategy.PaymentServiceTest.class, // Strategy pattern test
    org.daodao.patterns.observer.ObserverPatternPaymentServiceTest.class, // Observer pattern test
    PaymentProcessorDecoratorTest.class,
    PaymentGatewayAdapterTest.class,
    CommandProcessorTest.class
})
public class TestSuite {
}