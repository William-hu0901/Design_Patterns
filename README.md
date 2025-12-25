# Design Patterns Examples

This project demonstrates various design patterns implemented in Java 21, with a focus on financial and payment systems. Each pattern is implemented in its own directory with comprehensive tests and logging.

## Project Structure

```
src/
├── main/
│   ├── java/org/daodao/patterns/
│   │   ├── singleton/          # Singleton Pattern
│   │   ├── factory/            # Factory Pattern  
│   │   ├── strategy/           # Strategy Pattern
│   │   ├── observer/           # Observer Pattern
│   │   └── decorator/          # Decorator Pattern
│   └── resources/
│       └── application.properties
└── test/
    └── java/org/daodao/patterns/
        ├── singleton/
        ├── factory/
        ├── strategy/
        ├── observer/
        └── decorator/
```

## Design Patterns Implemented

### 1. Singleton Pattern
- **Location**: `org.daodao.patterns.singleton`
- **Purpose**: Ensures a class has only one instance and provides global access to it
- **Use Case**: Payment configuration manager that manages shared resources
- **Key Classes**: `PaymentConfigManager`

### 2. Factory Pattern
- **Location**: `org.daodao.patterns.factory`
- **Purpose**: Defines an interface for creating objects but lets subclasses alter the type of objects that will be created
- **Use Case**: Creating different types of payment processors based on requirements
- **Key Classes**: `PaymentProcessor`, `StandardPaymentProcessor`, `PremiumPaymentProcessor`, `PaymentProcessorFactory`

### 3. Strategy Pattern
- **Location**: `org.daodao.patterns.strategy`
- **Purpose**: Defines a family of algorithms, encapsulates each one, and makes them interchangeable
- **Use Case**: Implementing different fee calculation strategies for payments
- **Key Classes**: `FeeCalculationStrategy`, `StandardFeeStrategy`, `PremiumFeeStrategy`, `StrategyPaymentService`

### 4. Observer Pattern
- **Location**: `org.daodao.patterns.observer`
- **Purpose**: Defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified automatically
- **Use Case**: Notifying multiple services when a payment status changes
- **Key Classes**: `PaymentObserver`, `FraudDetectionService`, `NotificationService`, `PaymentService`

### 5. Decorator Pattern
- **Location**: `org.daodao.patterns.decorator`
- **Purpose**: Attaches additional responsibilities to an object dynamically
- **Use Case**: Adding different security layers, logging, or validation to payment processors
- **Key Classes**: `PaymentProcessor`, `PaymentProcessorDecorator`, `LoggingPaymentProcessor`, `SecurityPaymentProcessor`, `RetryPaymentProcessor`

### 6. Adapter Pattern
- **Location**: `org.daodao.patterns.adapter`
- **Purpose**: Allows objects with incompatible interfaces to work together
- **Use Case**: Integrating different payment gateways or external services
- **Key Classes**: `PaymentGateway`, `LegacyPaymentProcessor`, `ModernPaymentGateway`, `LegacyPaymentProcessorAdapter`, `ModernPaymentGatewayAdapter`

### 7. Command Pattern
- **Location**: `org.daodao.patterns.command`
- **Purpose**: Encapsulates a request as an object, thereby allowing for parameterization of clients with queues, requests, and operations
- **Use Case**: Transaction processing, audit trails, and undo/redo functionality
- **Key Classes**: `Command`, `Account`, `DepositCommand`, `WithdrawCommand`, `TransferCommand`, `CommandProcessor`

## Features

- **Financial Focus**: All examples are related to payment and financial systems
- **Error Handling**: Proper exception handling and validation mechanisms
- **Resource Management**: Proper resource cleanup and management
- **Logging**: Comprehensive logging using SLF4J and Logback
- **Configuration**: Configuration managed through application.properties
- **Testing**: Comprehensive unit tests with JUnit 5 and Mockito
- **Thread Safety**: Where applicable, implementations are thread-safe

## Dependencies

- Java 21
- SLF4J API
- Logback Classic
- JUnit 5
- Mockito
- Lombok (for annotations, though not used in this implementation)
- Maven

## Test Suite

The project includes a comprehensive test suite that can be run with:
```
mvn test
```

The test suite includes:
- `TestSuite.java` - Runs all pattern tests
- Individual tests for each pattern
- Integration tests demonstrating pattern combinations
- Proper logging for test execution

## Configuration

The application uses `application.properties` for configuration:
- Payment processor defaults
- Maximum payment amounts
- Retry limits
- Logging levels

## Building the Project

To build the project:
```
mvn clean compile
```

To run tests:
```
mvn test
```

To package the project:
```
mvn package
```