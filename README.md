# Claude Code Mastery Project

This project demonstrates all Claude Code features and serves as a comprehensive learning resource.

## Project Structure

```
claude-code-mastery-project/
├── .claude/
│   ├── commands/           # Custom slash commands
│   ├── agents/            # Custom subagents
│   └── settings.json      # Hooks and configuration
├── src/
│   └── main/java/com/example/
│       ├── auth/          # Authentication module
│       ├── api/           # REST API endpoints
│       ├── service/       # Business logic
│       └── util/          # Utility classes
├── test/                  # Unit and integration tests
├── docs/                  # Project documentation
├── CLAUDE.md             # Project memory and context
└── pom.xml               # Maven configuration
```

## Learning Exercises by Phase

### Phase 1: Basics
- Use `claude` to explore this codebase
- Try: `claude "explain the authentication flow"`
- Practice file references: `claude "review @src/main/java/com/example/auth/AuthService.java"`

### Phase 2: Core Workflows
- Fix intentional bugs in the code
- Refactor legacy patterns to modern Java
- Generate tests for uncovered methods
- Create a pull request for your changes

### Phase 3: Advanced Features
- Use Plan Mode: `claude --plan "how should we refactor the API layer?"`
- Try custom slash commands: `/review-security`
- Test the custom subagents

### Phase 4: Customization
- Modify slash commands in `.claude/commands/`
- Create your own hooks in `.claude/settings.json`
- Update `CLAUDE.md` with project-specific context

### Phase 5-7: Integration & Mastery
- Set up CI/CD with Claude Code
- Optimize cost using appropriate models
- Create advanced automation workflows

## Quick Start Commands

1. Explore codebase: `claude "give me an overview"`
2. Fix a bug: `claude "fix the NullPointerException in UserService"`
3. Run security review: `/review-security`
4. Generate tests: `/generate-tests UserService`
5. Create PR: `claude "create a PR for these authentication improvements"`

## Custom Features Demonstrated

- **5 Slash Commands**: review-security, generate-tests, optimize, architecture, deploy-check
- **3 Subagents**: security-reviewer, test-generator, performance-analyzer
- **4 Hooks**: PreToolUse (validation), PostToolUse (formatting), UserPromptSubmit, SessionStart
- **Memory System**: CLAUDE.md with project context and coding standards
