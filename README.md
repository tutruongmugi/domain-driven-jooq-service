# Domain Service

Modern Spring Boot 3.x microservice with PostgreSQL/jOOQ integration, Spring Cloud Config, and comprehensive observability.

## Tech Stack

- **Java 21** with Spring Boot 3.5.6
- **PostgreSQL** with jOOQ for type-safe SQL
- **Spring Cloud Config** for centralized configuration
- **OpenAPI/Swagger** for API documentation
- **Logstash** encoder for structured JSON logging
- **Testcontainers** for integration testing
- **JaCoCo** with 80% coverage gate

## Prerequisites

- Java 21
- Maven 3.8+
- Docker (for PostgreSQL and Testcontainers)
- Config Server (optional for local dev)

## Quick Start

### 1. Start PostgreSQL
```bash
docker run -d --name postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=domain_db -p 5432:5432 postgres:16-alpine
```

### 2. Build
```bash
mvn clean install
```

### 3. Run
```bash
# Dev profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Staging profile (requires Config Server)
export CONFIG_SERVER_URL=http://config-server:8888
export DB_USERNAME=postgres
export DB_PASSWORD=postgres
mvn spring-boot:run -Dspring-boot.run.profiles=staging
```

## API Documentation

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Spec**: http://localhost:8080/v3/api-docs

## Actuator Endpoints

- **Health**: http://localhost:8080/actuator/health
- **Metrics**: http://localhost:8080/actuator/metrics
- **Prometheus**: http://localhost:8080/actuator/prometheus

## jOOQ Code Generation

Generate jOOQ classes from database schema:

```bash
mvn jooq-codegen:generate \
  -Djooq.db.url=jdbc:postgresql://localhost:5432/domain_db \
  -Djooq.db.username=postgres \
  -Djooq.db.password=postgres
```

## Testing

```bash
# Unit tests
mvn test

# Integration tests
mvn verify

# Coverage report (target/site/jacoco/index.html)
mvn jacoco:report
```

## Docker Build

```bash
docker build -t domain-service:latest .
docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=dev domain-service:latest
```

## Project Structure

```
com.example.domain/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/             # Data transfer objects
├── service/         # Business logic
├── integration/     # External integrations
├── exception/       # Exception handlers
├── security/        # Security configuration
└── util/            # Utility classes
```

## Configuration Profiles

- **dev**: Local development with embedded config
- **staging**: Staging environment with Config Server
- **test**: Test profile with Testcontainers

## Observability

All requests include `x-request-id` header for distributed tracing. Logs are structured in JSON format with Logstash encoder.

## Coverage Gate

Build fails if code coverage drops below 80%.
