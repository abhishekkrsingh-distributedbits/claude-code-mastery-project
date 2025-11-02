# Claude Code Mastery - Exercises Checklist

Track your progress through the learning path. Check off each exercise as you complete it.

## Phase 1: Foundation (Week 1-2)

### Setup
- [ ] Install Claude Code CLI
- [ ] Authenticate with `/login`
- [ ] Navigate to the claude-code-mastery-project directory
- [ ] Run first command: `claude "give me an overview"`

### Basic Navigation
- [ ] Use `/help` to see available commands
- [ ] Use `/model` to change between models
- [ ] Use `/cost` to check token usage
- [ ] Use `/clear` to start fresh conversation

### File References
- [ ] Use `@` to reference a specific file
- [ ] Use `@` to reference a directory
- [ ] Combine multiple file references in one query
- [ ] Let Claude auto-detect relevant files

### Session Management
- [ ] Start an interactive session
- [ ] Exit and resume with `-c`
- [ ] Use `-r <session-id>` to resume specific session
- [ ] Use one-off mode: `claude "quick question"`

## Phase 2: Core Workflows (Week 3-4)

### Code Understanding
- [ ] Get codebase overview
- [ ] Find where specific functionality is implemented
- [ ] Trace a feature from API to service layer
- [ ] Understand authentication flow

### Bug Fixing
- [ ] Fix NullPointerException in AuthService
- [ ] Fix thread safety in UserService
- [ ] Fix SQL injection vulnerability
- [ ] Fix hardcoded credentials
- [ ] Fix incorrect HTTP status codes

### Refactoring
- [ ] Refactor LegacyHelper to modern Java
- [ ] Convert null returns to Optional
- [ ] Improve error handling
- [ ] Extract reusable components
- [ ] Apply design patterns

### Testing
- [ ] Generate tests for AuthService
- [ ] Generate tests for UserService
- [ ] Generate tests for UserController
- [ ] Achieve 80%+ code coverage
- [ ] Write integration tests

### Git Integration
- [ ] Initialize git repository
- [ ] Create meaningful commits with Claude
- [ ] Create feature branches
- [ ] Generate pull request descriptions
- [ ] Get code review from Claude

## Phase 3: Advanced Features (Week 5-6)

### Plan Mode
- [ ] Use plan mode for refactoring analysis
- [ ] Plan architectural changes
- [ ] Analyze migration strategies
- [ ] Evaluate multiple approaches

### Extended Thinking
- [ ] Use extended thinking for complex architecture
- [ ] Deep analysis of performance optimization
- [ ] Complex debugging scenarios
- [ ] System design decisions

### Slash Commands (Built-in)
- [ ] Try all 5 custom slash commands
- [ ] `/review-security` - Run security audit
- [ ] `/generate-tests <class>` - Generate tests
- [ ] `/optimize` - Performance analysis
- [ ] `/architecture` - Generate architecture docs
- [ ] `/deploy-check <env>` - Pre-deployment checks

### Subagents
- [ ] Trigger security-reviewer agent
- [ ] Trigger test-generator agent
- [ ] Trigger performance-analyzer agent
- [ ] Understand when agents are auto-invoked
- [ ] Read subagent configurations

## Phase 4: Customization (Week 7-8)

### Custom Slash Commands
- [ ] Read existing command files
- [ ] Modify a command (e.g., add new security check)
- [ ] Create your own slash command
- [ ] Use arguments in commands ($1, $2, $ARGUMENTS)
- [ ] Use bash execution in commands (!)
- [ ] Add frontmatter metadata
- [ ] Test your custom command

### Hooks
- [ ] Understand PreToolUse hooks
- [ ] Understand PostToolUse hooks
- [ ] Test the bash validation hook
- [ ] Test the auto-formatting hook
- [ ] Create your own hook
- [ ] Use hooks for automation

### Project Memory
- [ ] Read CLAUDE.md
- [ ] Add project-specific context
- [ ] Document coding standards
- [ ] Add architecture notes
- [ ] Test that Claude uses the memory

### Custom Subagents
- [ ] Read existing subagent files
- [ ] Modify a subagent configuration
- [ ] Create your own subagent
- [ ] Test subagent invocation
- [ ] Create user-level subagent in ~/.claude/agents/

## Phase 5: Integration & Automation (Week 9-10)

### CI/CD
- [ ] Create GitHub Actions workflow
- [ ] Set up GitLab CI/CD
- [ ] Use headless mode in scripts
- [ ] Automate PR creation
- [ ] Automate code reviews

### Output Formats
- [ ] Generate text output
- [ ] Generate JSON output
- [ ] Use streaming JSON
- [ ] Pipe output to other commands
- [ ] Integrate in shell scripts

### Dev Containers
- [ ] Set up dev container
- [ ] Configure isolation
- [ ] Test reproducible environment
- [ ] Share container config with team

### MCP Integration
- [ ] Understand MCP concept
- [ ] Configure an MCP server
- [ ] Use MCP-provided tools
- [ ] Create custom MCP integration

## Phase 6: Enterprise & Optimization (Week 11-12)

### Security Best Practices
- [ ] Review IAM configuration
- [ ] Set up access control
- [ ] Test prompt injection protection
- [ ] Audit MCP security
- [ ] Review IDE security

### Cost Optimization
- [ ] Monitor token usage with `/cost`
- [ ] Use appropriate models (haiku vs sonnet)
- [ ] Implement prompt caching
- [ ] Optimize context size
- [ ] Set up team rate limits

### Advanced Patterns
- [ ] Use git worktrees for parallel sessions
- [ ] Create plugin agents
- [ ] Build custom skills
- [ ] Develop reusable command libraries
- [ ] Share configurations with team

## Practice Challenges

### Challenge 1: Security Overhaul
- [ ] Run `/review-security`
- [ ] Fix all Critical severity issues
- [ ] Fix all High severity issues
- [ ] Fix all Medium severity issues
- [ ] Create security test suite
- [ ] Document security improvements

### Challenge 2: Performance Sprint
- [ ] Run `/optimize`
- [ ] Fix all High priority issues
- [ ] Benchmark before/after
- [ ] Add performance tests
- [ ] Document optimizations

### Challenge 3: Legacy Modernization
- [ ] Refactor LegacyHelper completely
- [ ] Use Java 17 features
- [ ] Add proper error handling
- [ ] Make thread-safe
- [ ] Add comprehensive tests

### Challenge 4: Test Coverage
- [ ] Generate tests for all classes
- [ ] Achieve 100% method coverage
- [ ] Add integration tests
- [ ] Add edge case tests
- [ ] Set up coverage reporting

### Challenge 5: Architecture Documentation
- [ ] Run `/architecture`
- [ ] Create system diagrams
- [ ] Document all patterns
- [ ] Create API documentation
- [ ] Build developer onboarding guide

## Advanced Challenges

### Multi-file Refactoring
- [ ] Extract authentication to multiple classes
- [ ] Implement proper service layer
- [ ] Add repository pattern
- [ ] Create DTOs for all endpoints
- [ ] Implement proper exception handling

### Feature Development
- [ ] Add password reset functionality
- [ ] Implement email verification
- [ ] Add user roles and permissions
- [ ] Create admin dashboard
- [ ] Add rate limiting

### Migration Planning
- [ ] Plan OAuth 2.0 migration
- [ ] Plan microservices migration
- [ ] Plan database migration
- [ ] Create rollback strategies
- [ ] Document migration steps

## Mastery Goals

By the end of this program, you should be able to:

- [ ] Use Claude Code confidently for daily development
- [ ] Create custom slash commands for your workflow
- [ ] Build specialized subagents for your team
- [ ] Integrate Claude Code into CI/CD pipelines
- [ ] Optimize costs through appropriate tool usage
- [ ] Set up enterprise-grade security
- [ ] Teach others to use Claude Code
- [ ] Contribute to Claude Code community

## Progress Tracking

**Completion Stats:**
- Phase 1: ___/12 exercises
- Phase 2: ___/15 exercises
- Phase 3: ___/12 exercises
- Phase 4: ___/15 exercises
- Phase 5: ___/10 exercises
- Phase 6: ___/9 exercises
- Challenges: ___/5 completed
- Advanced: ___/3 completed

**Total Progress: ___/81 (____%)**

## Notes

Use this space to track your learning notes, challenges, and insights:

---

**Week 1:**


---

**Week 2:**


---

**Continue tracking your progress...**
