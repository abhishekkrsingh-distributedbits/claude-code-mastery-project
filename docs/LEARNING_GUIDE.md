# Claude Code Learning Guide

## How to Use This Project

This project is designed as a hands-on learning environment for mastering Claude Code. Each component demonstrates specific features and contains intentional issues for practice.

## Learning Path

### Week 1-2: Getting Started

#### Exercise 1: Basic Exploration
```bash
cd claude-code-mastery-project
claude "give me an overview of this codebase"
claude "explain the authentication flow"
claude "what are the main security issues?"
```

#### Exercise 2: File References
```bash
claude "analyze @src/main/java/com/example/auth/AuthService.java"
claude "review @src/main/java/com/example/util/"
claude "explain @pom.xml dependencies"
```

#### Exercise 3: Session Management
```bash
# Start a session and track it
claude "help me understand the user service"
# Later, resume the conversation
claude -c "now let's look at the API layer"
```

### Week 3-4: Core Workflows

#### Exercise 4: Bug Fixing
Find and fix these intentional bugs:

1. **NullPointerException in AuthService:38**
   ```bash
   claude "fix the NPE in AuthService.authenticate method"
   ```

2. **Thread Safety in UserService**
   ```bash
   claude "fix the thread safety issues in UserService"
   ```

3. **SQL Injection Risk**
   ```bash
   claude "fix the SQL injection vulnerability in UserController"
   ```

#### Exercise 5: Refactoring
```bash
claude "refactor LegacyHelper.java to use modern Java patterns"
claude "convert AuthService to use Optional instead of null"
claude "improve error handling in UserController"
```

#### Exercise 6: Test Generation
```bash
claude "generate comprehensive tests for AuthService"
claude "create integration tests for UserController"
```

#### Exercise 7: Git Workflow
```bash
git init
claude "commit these security improvements with a descriptive message"
claude "create a pull request for the refactoring changes"
```

### Week 5-6: Advanced Features

#### Exercise 8: Plan Mode
```bash
claude --plan "how should we refactor the entire authentication system?"
claude --plan "analyze the impact of making UserService thread-safe"
```

#### Exercise 9: Custom Slash Commands
```bash
# Try the pre-built commands
claude
> /review-security
> /generate-tests AuthService
> /optimize
> /architecture
> /deploy-check production
```

#### Exercise 10: Modify Slash Commands
1. Open `.claude/commands/review-security.md`
2. Add a new security check
3. Test your changes

#### Exercise 11: Subagents
```bash
# Subagents will be automatically invoked
claude "perform a security audit"  # Triggers security-reviewer agent
claude "generate tests for all services"  # Triggers test-generator agent
claude "find performance bottlenecks"  # Triggers performance-analyzer agent
```

### Week 7-8: Customization

#### Exercise 12: Create Your Own Slash Command
Create `.claude/commands/my-command.md`:
```markdown
---
description: Your custom command
model: sonnet
---

# Your Task Description
...
```

#### Exercise 13: Add Custom Hooks
Modify `.claude/settings.json` to add:
- Pre-commit formatting
- Automatic test running
- Custom validation rules

#### Exercise 14: Create a Custom Subagent
Create `.claude/agents/code-reviewer.md`:
```markdown
# Code Reviewer Agent
You are a specialized code review expert...
```

### Week 9-10: Integration

#### Exercise 15: CI/CD Setup
```bash
# Create GitHub Actions workflow
claude "create a GitHub Actions workflow that runs tests and security scans"
```

#### Exercise 16: Output Formats
```bash
# Generate JSON output
claude --output json "analyze code quality metrics"

# Use in shell scripts
SECURITY_SCORE=$(claude -p "rate security from 1-10" --output text)
```

#### Exercise 17: Headless Mode
Create a script that uses Claude Code for automation:
```bash
#!/bin/bash
claude -p "run security scan and output results to security-report.md"
```

## Intentional Issues to Practice On

### Security Issues (AuthService.java)
- Line 23: Hardcoded secret key
- Line 50: Missing null checks
- Line 52: Will throw NPE
- Line 56: Returns null instead of Optional

### Performance Issues (UserService.java)
- Line 23: Non-thread-safe HashMap
- Line 55: Inefficient O(n) linear search
- Line 76: No pagination
- Line 85: N+1 problem in batch updates
- Line 94: String concatenation in loop

### Legacy Patterns (LegacyHelper.java)
- Line 17: Using Vector instead of modern collections
- Line 20: Thread-unsafe SimpleDateFormat
- Line 41: String concatenation in loop
- Line 74: Poor interrupt handling

### API Issues (UserController.java)
- Line 34: No input validation
- Line 39: Wrong HTTP status code
- Line 49: No authentication
- Line 62: No authorization check
- Line 75: Potential SQL injection

## Practice Challenges

### Challenge 1: Complete Security Overhaul
Fix all security issues in the codebase. Use:
```bash
/review-security
```
Then systematically fix each issue.

### Challenge 2: Performance Optimization
Optimize UserService for 10,000 users. Use:
```bash
/optimize
```

### Challenge 3: Modernize Legacy Code
Refactor LegacyHelper.java to use:
- Java 17 features
- Modern collections
- Proper error handling
- Thread-safe patterns

### Challenge 4: Achieve 100% Test Coverage
Generate and write tests for all classes:
```bash
/generate-tests AuthService
/generate-tests UserService
/generate-tests UserController
```

### Challenge 5: Architecture Documentation
Create comprehensive architecture docs:
```bash
/architecture
```

## Advanced Exercises

### Exercise 18: Multi-file Refactoring
```bash
claude "extract the authentication logic into separate classes for token generation, validation, and user management"
```

### Exercise 19: Feature Addition
```bash
claude "add a password reset feature with email verification"
```

### Exercise 20: Migration Planning
```bash
claude --plan "create a plan to migrate from JWT to OAuth 2.0"
```

## Tips for Learning

1. **Start Small**: Begin with simple commands and gradually use more features
2. **Experiment**: Try different models (haiku, sonnet, opus) for different tasks
3. **Read Output**: Pay attention to Claude's explanations
4. **Iterate**: Use `-c` to continue conversations and refine solutions
5. **Customize**: Modify slash commands and agents to fit your workflow
6. **Track Costs**: Use `/cost` regularly to understand token usage
7. **Save Sessions**: Important conversations can be resumed with `-r`

## Next Steps

After completing these exercises:

1. Apply Claude Code to your real projects
2. Create custom slash commands for your workflow
3. Build team-specific subagents
4. Integrate into your CI/CD pipeline
5. Share your learnings with the team

## Resources

- Claude Code Docs: https://docs.claude.com/en/docs/claude-code
- This project's README: ../README.md
- Project memory: ../CLAUDE.md
- Custom commands: ../.claude/commands/
- Subagents: ../.claude/agents/

Happy Learning!
