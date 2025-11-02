---
description: Analyze and document system architecture
model: sonnet
allowed-tools: [Read, Grep, Task]
---

# Architecture Analysis

Generate comprehensive architecture documentation for this project.

## Documentation Sections

1. **System Overview**
   - High-level architecture diagram (ASCII art or Mermaid)
   - Key components and their responsibilities
   - Technology stack

2. **Layer Analysis**
   - Controller layer: @src/main/java/com/example/api/
   - Service layer: @src/main/java/com/example/service/
   - Repository layer (if exists)
   - Dependencies between layers

3. **Design Patterns**
   - Identify patterns in use (Singleton, Factory, Strategy, etc.)
   - Evaluate appropriateness
   - Suggest pattern improvements

4. **Data Flow**
   - Request/response lifecycle
   - Authentication flow
   - Error handling flow

5. **Integration Points**
   - External APIs
   - Database connections
   - Message queues
   - Cache systems

6. **Scalability Assessment**
   - Current limitations
   - Horizontal scaling opportunities
   - Vertical scaling considerations
   - Microservices migration path

7. **Technical Debt**
   - Architectural smells
   - Coupling issues
   - Missing abstractions

Create a comprehensive `docs/ARCHITECTURE.md` file with all findings.
