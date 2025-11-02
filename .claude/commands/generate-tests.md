---
description: Generate comprehensive unit tests for specified class
model: sonnet
---

# Test Generation Task

Generate comprehensive unit tests for: **$1**

## Requirements

1. **Test Framework**: Use JUnit 5 and Mockito
2. **Coverage**: Aim for 100% method coverage
3. **Test Cases**: Include:
   - Happy path scenarios
   - Edge cases
   - Error conditions
   - Boundary values
   - Null/empty input handling

4. **Pattern**: Follow AAA (Arrange, Act, Assert)

5. **Naming**: Use descriptive test names like `givenValidUser_whenAuthenticate_thenReturnToken()`

## Steps

1. Read the source file: @src/main/java/com/example/$1.java
2. Analyze all public methods
3. Identify dependencies for mocking
4. Generate test class with:
   - Proper imports
   - @BeforeEach setup
   - Mocked dependencies
   - Test methods for each scenario
   - Assertions using AssertJ

5. Create the test file in appropriate location
6. Run tests to verify they compile and pass

**Note**: If $1 is not provided, ask which class to generate tests for.
