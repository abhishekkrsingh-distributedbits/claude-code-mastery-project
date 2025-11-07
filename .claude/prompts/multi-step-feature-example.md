# Multi-Step Feature Implementation: User Profile Management

## Objective
Implement a complete user profile management feature with REST API endpoints, service layer, repository, DTOs, validation, tests, and documentation.

## Context
This is a Spring Boot application following layered architecture (Controller -> Service -> Repository). We need to add functionality for users to manage their profiles including updating personal information and preferences.

## Requirements

### Step 1: Create Domain Model
- Create a `UserProfile` entity in `src/main/java/com/example/domain/`
- Fields: id (Long), userId (String), firstName, lastName, email, phoneNumber, bio, avatarUrl, preferences (JSON/Map), createdAt, updatedAt
- Add proper JPA annotations
- Include validation constraints (@NotNull, @Email, @Size, etc.)
- Implement equals/hashCode based on id

### Step 2: Create DTOs
- Create `UserProfileRequest` DTO for profile updates
- Create `UserProfileResponse` DTO for API responses
- Add validation annotations to request DTO
- Include JavaDoc for all fields

### Step 3: Implement Repository Layer
- Create `UserProfileRepository` interface extending `JpaRepository`
- Add custom query methods:
  - `Optional<UserProfile> findByUserId(String userId)`
  - `List<UserProfile> findByEmailContaining(String email)`
- Add appropriate index annotations for performance

### Step 4: Implement Service Layer
- Create `UserProfileService` interface with methods:
  - `UserProfileResponse getProfile(String userId)`
  - `UserProfileResponse updateProfile(String userId, UserProfileRequest request)`
  - `void deleteProfile(String userId)`
- Create `UserProfileServiceImpl` implementation
- Add proper exception handling (throw custom `ProfileNotFoundException`)
- Include logging at INFO level for operations
- Use constructor injection for dependencies

### Step 5: Implement Controller Layer
- Create `UserProfileController` with REST endpoints:
  - `GET /api/v1/users/{userId}/profile` - Get profile
  - `PUT /api/v1/users/{userId}/profile` - Update profile
  - `DELETE /api/v1/users/{userId}/profile` - Delete profile
- Add @Valid annotation for request validation
- Include OpenAPI/Swagger annotations
- Return appropriate HTTP status codes (200, 404, 400)
- Add security annotation to restrict access to authenticated users

### Step 6: Exception Handling
- Create `ProfileNotFoundException` extending RuntimeException
- Add handler in global `@ControllerAdvice` for this exception
- Return proper error response with status 404

### Step 7: Write Unit Tests
- Create `UserProfileServiceTest` with minimum 80% coverage
- Test cases:
  - Get profile - success case
  - Get profile - user not found
  - Update profile - success case
  - Update profile - validation errors
  - Delete profile - success case
- Use Mockito to mock repository
- Follow AAA pattern (Arrange, Act, Assert)

### Step 8: Write Integration Tests
- Create `UserProfileControllerIntegrationTest`
- Use `@SpringBootTest` and `MockMvc`
- Test all endpoints with:
  - Happy path scenarios
  - Error scenarios (404, 400)
  - Authentication/authorization
- Use test database (H2 in-memory)

### Step 9: Add API Documentation
- Add comprehensive OpenAPI annotations to controller
- Include request/response examples
- Document all error codes
- Add descriptions for all parameters

### Step 10: Security Review
- Verify no sensitive data in logs
- Ensure user can only access their own profile
- Validate all inputs properly
- Check SQL injection protection (should be automatic with JPA)
- Add rate limiting considerations (document if not implementing)

## Success Criteria
- [ ] All code follows Google Java Style Guide
- [ ] Test coverage is at least 80%
- [ ] All tests pass
- [ ] No security vulnerabilities
- [ ] API documentation is complete
- [ ] Code is properly commented
- [ ] Follows existing project architecture patterns
- [ ] Integration tests verify end-to-end functionality

## Implementation Notes
- Use the existing project structure and patterns
- Follow the naming conventions used in auth module
- Ensure consistency with existing error handling
- Add appropriate logging statements
- Use constructor injection, not field injection

## Testing Instructions
After implementation:
1. Run unit tests: `./mvnw test`
2. Run integration tests: `./mvnw verify`
3. Check coverage: `./mvnw jacoco:report`
4. Start application: `./mvnw spring-boot:run`
5. Test endpoints manually using Swagger UI at http://localhost:8080/swagger-ui.html

## Additional Considerations
- Consider caching for frequently accessed profiles
- Think about partial updates (PATCH) vs full updates (PUT)
- Plan for future features like profile pictures upload
- Consider GDPR compliance for data deletion
- Add audit logging for profile changes

## Questions to Consider
- Should email changes require verification?
- What fields should be mandatory vs optional?
- Should we maintain profile change history?
- What are the rate limiting requirements?

---

**Note**: This is a complex multi-step task. Claude Code should:
1. Use TodoWrite to track each step
2. Ask clarifying questions before starting
3. Implement incrementally, completing tests for each layer
4. Run tests after each major step
5. Report progress and any issues encountered
