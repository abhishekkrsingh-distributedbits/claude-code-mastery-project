# Project Memory: Claude Code Mastery Project

## Project Context

This is a learning project designed to demonstrate all Claude Code features. It's a sample Java Spring Boot application with intentional examples for learning purposes.

## Coding Standards

### Java Conventions
- Use Java 17 features
- Follow Google Java Style Guide
- Prefer composition over inheritance
- Use Optional instead of null returns
- Write self-documenting code with meaningful names

### Testing Requirements
- Minimum 80% code coverage
- Use JUnit 5 and Mockito
- Follow AAA pattern (Arrange, Act, Assert)
- Write integration tests for all API endpoints

### Security Guidelines
- Never hardcode credentials
- Validate all user inputs
- Use prepared statements for SQL
- Implement proper authentication and authorization
- Log security-relevant events

## Architecture Patterns

- **Layered Architecture**: Controller -> Service -> Repository
- **Dependency Injection**: Use Spring's @Autowired sparingly, prefer constructor injection
- **DTOs**: Separate domain models from API models
- **Exception Handling**: Use @ControllerAdvice for global exception handling

## Key Components

### Authentication Module (`auth/`)
Handles user authentication using JWT tokens. Uses BCrypt for password hashing.

### API Layer (`api/`)
RESTful endpoints following OpenAPI 3.0 specification. All endpoints return consistent response format.

### Service Layer (`service/`)
Business logic isolated from controllers. Each service focuses on a single responsibility.

### Utilities (`util/`)
Shared helper classes for validation, formatting, and common operations.

## Development Workflow

1. Create feature branch from `main`
2. Write tests first (TDD approach)
3. Implement feature
4. Run tests and linting
5. Create PR with descriptive summary
6. Code review by peers (or Claude!)
7. Merge after approval

## Known Issues for Learning

The codebase contains intentional issues for learning purposes:
- Some methods lack null checks
- Legacy code patterns in `util/LegacyHelper.java`
- Missing test coverage in certain areas
- Performance optimization opportunities
- Security improvements needed

These are great opportunities to practice using Claude Code!
