# Spring Boot RabbitMQ example instructions

- Java 8, Spring Boot 2 and JUnit 4. Run `mvn clean verify` with JDK 8.
- Tests use in-memory H2. Never point them at an existing MySQL database.
- `RabbitMqIntegrationTest` runs only when `TEST_RABBITMQ_HOST` is set (and `TEST_RABBITMQ_PORT` if needed). Use a disposable broker container, not a shared one.
- This is a fork. Keep the original attribution.
