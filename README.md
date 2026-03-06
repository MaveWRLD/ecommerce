# E-commerce Multi-Vendor Platform API

A modern, scalable multi-vendor e-commerce REST API built with Spring Boot, designed for high performance and enterprise-grade features.

## 🚀 Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Java Version**: 21 (LTS)
- **Database**: PostgreSQL 16
- **ORM**: Spring Data JPA with Hibernate
- **Migration**: Liquibase (YAML format)
- **Caching**: Redis
- **Messaging**: Apache Kafka
- **Search**: Elasticsearch
- **Security**: Spring Security with JWT
- **Documentation**: SpringDoc OpenAPI (Swagger)
- **Build Tool**: Maven
- **Containerization**: Docker & Docker Compose

## ✨ Key Features

### Core Functionality
- Multi-vendor marketplace architecture
- Role-based access control (CUSTOMER, ADMIN, VENDOR)
- User authentication and authorization with JWT
- Product catalog management
- Hierarchical category structure
- User profiles and address management

### Infrastructure
- Redis caching for improved performance
- Kafka messaging for event-driven architecture
- Elasticsearch for advanced product search
- Database migrations with Liquibase
- Docker containerization
- Health checks and monitoring with Actuator
- Prometheus metrics integration

### Code Quality
- Google Java Style formatting
- JUnit 5 for unit testing (TDD approach)
- Testcontainers for integration testing
- JaCoCo for code coverage
- Checkstyle for code quality

## 📁 Project Structure

```
src/main/java/com/ecommerce/api/
├── config/              # Configuration classes
├── controller/v1/       # REST controllers (versioned)
├── dto/                # Data Transfer Objects
│   ├── request/        # Request DTOs
│   └── response/       # Response DTOs
├── exception/          # Exception handlers
├── mapper/             # MapStruct mappers
├── messaging/          # Kafka producers & consumers
│   ├── producer/
│   └── consumer/
├── model/              # JPA entities
├── repository/         # Spring Data repositories
├── search/             # Elasticsearch components
├── security/           # Security configuration
├── service/            # Business logic
│   └── impl/          # Service implementations
└── util/              # Utility classes
```

## 🏗️ Domain Models

- **User**: Authentication with multi-role support
- **Profile**: User profile information
- **Product**: Product catalog with vendor association
- **Category**: Hierarchical product categories
- **Address**: User shipping and billing addresses

All models include:
- Audit trails (createdAt, updatedAt)
- Soft delete support where applicable

## 🔧 Getting Started

### Prerequisites

- JDK 21 or higher
- Maven 3.9+
- Docker & Docker Compose
- PostgreSQL 16 (if running locally)

### Quick Start with Docker

1. **Clone the repository**
```bash
git clone <repository-url>
cd ecommerce-api
```

2. **Start all services**
```bash
cd docker
docker-compose up -d
```

This will start:
- PostgreSQL on port 5432
- Redis on port 6379
- Kafka on port 9092
- Elasticsearch on port 9200
- The API on port 8080

3. **Access the API**
- API: http://localhost:8080/api
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- Health Check: http://localhost:8080/api/actuator/health

### Local Development Setup

1. **Configure environment variables**

Copy `.env` and update with your settings:
```bash
cp .env .env.local
# Edit .env.local with your database credentials
```

2. **Create database**
```sql
CREATE DATABASE ecommerce_db;
```

3. **Run the application**
```bash
mvn spring-boot:run
```

### Database Migrations

Liquibase migrations are in `src/main/resources/db/changelog/`

**Run migrations manually:**
```bash
mvn liquibase:update
```

**Rollback last changeset:**
```bash
mvn liquibase:rollback -Dliquibase.rollbackCount=1
```

**Generate changelog from JPA entities:**
```bash
mvn liquibase:diff
```

## 🧪 Testing

### Run all tests
```bash
mvn test
```

### Run with coverage
```bash
mvn clean test jacoco:report
```

Coverage report: `target/site/jacoco/index.html`

### Integration tests
Uses Testcontainers for PostgreSQL, Kafka, and Redis:
```bash
mvn verify
```

## 🎨 Code Style

This project follows Google Java Style Guide.

**Format code:**
```bash
mvn fmt:format
```

**Check style:**
```bash
mvn checkstyle:check
```

## 📊 Monitoring

### Actuator Endpoints
- Health: `/actuator/health`
- Metrics: `/actuator/metrics`
- Prometheus: `/actuator/prometheus`

### Liveness & Readiness Probes
- Liveness: `/actuator/health/liveness`
- Readiness: `/actuator/health/readiness`

## 🚦 API Versioning

APIs are versioned through URL path:
- v1: `/api/v1/*`

Future versions will be added as `/api/v2/*`, etc.

## 📝 Documentation

### API Documentation
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api/v3/api-docs

### Additional Documentation
See the `docs/` directory for:
- Architecture Decision Records (ADRs)
- API usage guides
- Deployment guides

## 🔄 CI/CD

*CI/CD pipeline configuration coming soon*

## 🤝 Contributing

1. Follow Google Java Style Guide
2. Write tests for new features (TDD approach)
3. Ensure code coverage meets minimum threshold
4. Update documentation
5. Create meaningful commit messages

## 📄 License

MIT License

## 👥 Support

For questions and support, please open an issue in the repository.
