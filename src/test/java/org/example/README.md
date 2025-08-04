# Test Structure

This directory contains the tests for the Customer API application. The tests are organized into two main categories:

## Unit Tests

Unit tests are located in the `unit` directory and are further organized by component type:

- `unit/controller`: Contains tests for the controller layer
- `unit/service`: Contains tests for the service layer

Unit tests focus on testing individual components in isolation, with dependencies mocked or stubbed.

## Integration Tests

Integration tests are located in the `integration` directory and are also organized by component type:

- `integration/controller`: Contains tests for the controller layer with real service dependencies
- `integration/service`: Contains tests for the service layer with real repository dependencies

Integration tests focus on testing the interaction between components and with external systems like databases.

## Running Tests

### Running All Tests

To run all tests, use the following command:

```bash
./gradlew test
```

### Running Unit Tests Only

To run only the unit tests, use the following command:

```bash
./gradlew test --tests "org.example.unit.*"
```

### Running Integration Tests Only

To run only the integration tests, use the following command:

```bash
./gradlew test --tests "org.example.integration.*"
```

### Running Specific Test Classes

To run a specific test class, use the following command:

```bash
./gradlew test --tests "org.example.unit.controller.CustomerControllerTest"
```

### Running Specific Test Methods

To run a specific test method, use the following command:

```bash
./gradlew test --tests "org.example.unit.controller.CustomerControllerTest.testCreateCustomerSuccess"
```