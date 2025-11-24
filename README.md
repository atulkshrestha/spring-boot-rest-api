# Spring Boot REST API

A Spring Boot 3.3 REST API built with Java 21, featuring JPA (with mock data), PostgreSQL support, OpenAPI documentation, and comprehensive testing.

## Features

- ✅ Spring Boot 3.3
- ✅ Java 21
- ✅ REST API with 2 endpoints
- ✅ Mock data repository (no database required)
- ✅ OpenAPI/Swagger documentation
- ✅ Unit and Integration tests
- ✅ Maven build system
- ✅ GitHub Actions for PR reviews

## API Endpoints

1. **POST** `/api/v1/users` - Create a new user
2. **GET** `/api/v1/users/{id}` - Get user by ID
3. **GET** `/api/v1/users` - Get all users

## API Documentation

Once the application is running, access:
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

## Building and Running

### Prerequisites
- JDK 21 or higher
- Maven 3.6+

### Build
```bash
mvn clean install
```

### Run
```bash
mvn spring-boot:run
```

### Run Tests
```bash
mvn test
```

## GitHub Actions

This repository includes automated PR review workflows:

1. **PR Code Review** (`.github/workflows/pr-review.yml`)
   - Runs on every PR
   - Executes tests and code quality checks
   - Posts review comments with suggestions

2. **Advanced PR Review** (`.github/workflows/pr-review-advanced.yml`)
   - More detailed code analysis
   - Detects code smells and patterns
   - Provides inline suggestions

## Project Structure

```
src/
├── main/
│   ├── java/com/example/restapi/
│   │   ├── controller/    # REST controllers
│   │   ├── service/       # Business logic
│   │   ├── repository/    # Data access (mock implementation)
│   │   ├── entity/        # Domain models
│   │   ├── dto/           # Data transfer objects
│   │   └── config/        # Configuration classes
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/restapi/
        ├── controller/    # Controller tests
        ├── service/       # Service tests
        └── integration/   # Integration tests
```

## Technologies

- Spring Boot 3.3
- Java 21
- Maven
- Lombok
- OpenAPI/Swagger
- JUnit 5
- Mockito

## License

This project is licensed under the MIT License.

