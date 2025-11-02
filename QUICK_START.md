# Quick Start Guide - Claude Code Mastery

## Your First 5 Minutes

### 1. Navigate to Project
```bash
cd /Users/abhishekconqueror/claude_code/claude-code-mastery-project
```

### 2. Start Claude Code
```bash
claude
```

### 3. Try These Commands

**Get an Overview:**
```
give me an overview of this codebase
```

**Explore Authentication:**
```
explain how authentication works in this project
```

**Find Security Issues:**
```
what are the main security vulnerabilities?
```

**Try a Custom Slash Command:**
```
/review-security
```

**Exit:**
```
/exit
```

## Your First Hour

### Explore the Codebase
```bash
# Start interactive session
claude

# Inside Claude Code:
> explain the project structure
> what intentional issues exist for learning?
> show me the authentication flow from @src/main/java/com/example/api/UserController.java to @src/main/java/com/example/auth/AuthService.java
```

### Fix Your First Bug
```bash
claude "fix the NullPointerException in AuthService line 52"
```

### Generate Your First Tests
```bash
claude
> /generate-tests auth/AuthService
```

### Run Security Scan
```bash
claude
> /review-security
```

## Your First Day

### Complete Exercises from Phase 1
1. ✅ Basic exploration (30 min)
2. ✅ File references practice (20 min)
3. ✅ Session management (20 min)
4. ✅ Try all custom slash commands (30 min)

See: `docs/LEARNING_GUIDE.md` for detailed exercises

### Fix Multiple Bugs
Work through the intentional bugs:
- [ ] NullPointerException in AuthService
- [ ] Thread safety in UserService
- [ ] Hardcoded secrets
- [ ] SQL injection risks
- [ ] Missing input validation

### Create Your First Git Commit
```bash
git init
git add .
claude "commit these initial files with a descriptive message"
```

## Your First Week

Follow the **12-Week Mastery Roadmap** in README.md:

**Week 1 Focus:**
- [ ] Installation & Setup
- [ ] Basic Commands & Navigation
- [ ] File & Context Management
- [ ] Complete 5+ basic exercises

**Track Progress:**
Use `docs/EXERCISES_CHECKLIST.md` to track your progress

## Key Files to Know

### Documentation
- `README.md` - Project overview & 12-week roadmap
- `QUICK_START.md` - This file (fastest path to productivity)
- `docs/LEARNING_GUIDE.md` - Detailed exercises & examples
- `docs/EXERCISES_CHECKLIST.md` - Track your progress
- `CLAUDE.md` - Project memory & coding standards

### Configuration
- `.claude/settings.json` - Hooks and preferences
- `.claude/commands/` - Custom slash commands (5 included)
- `.claude/agents/` - Custom subagents (3 included)

### Code (with intentional issues)
- `src/main/java/com/example/auth/AuthService.java` - Security issues
- `src/main/java/com/example/service/UserService.java` - Performance issues
- `src/main/java/com/example/api/UserController.java` - API security issues
- `src/main/java/com/example/util/LegacyHelper.java` - Legacy patterns

## Custom Features Included

### 5 Slash Commands
1. `/review-security` - Comprehensive security audit
2. `/generate-tests <class>` - Generate unit tests
3. `/optimize` - Performance analysis
4. `/architecture` - Generate architecture docs
5. `/deploy-check <env>` - Pre-deployment checklist

### 3 Subagents
1. **security-reviewer** - Specialized security expert
2. **test-generator** - Testing specialist
3. **performance-analyzer** - Performance optimization expert

### 4 Hooks
1. **PreToolUse** - Validates dangerous bash commands
2. **PostToolUse** - Auto-formats Java files
3. **UserPromptSubmit** - Warns about sensitive data
4. **SessionStart** - Shows welcome message

## Common Commands Reference

```bash
# Interactive mode
claude

# One-off query
claude "describe this codebase"

# Auto-exit mode
claude -p "quick question"

# Continue last session
claude -c

# Resume specific session
claude -r <session-id>

# Use specific model
claude --model haiku "quick analysis"

# Plan mode (read-only)
claude --plan "how should we refactor auth?"
```

## Inside Claude Code Session

```bash
# Help
/help

# Check cost
/cost

# Change model
/model haiku
/model sonnet

# Clear conversation
/clear

# Reference files
explain @src/main/java/com/example/auth/AuthService.java

# Custom commands
/review-security
/generate-tests UserService
/optimize
/architecture
/deploy-check production

# Exit
/exit
```

## Learning Path Summary

**Beginner (Week 1-2):** Basic commands, file references, simple queries
**Intermediate (Week 3-4):** Bug fixing, refactoring, testing, git integration
**Advanced (Week 5-6):** Plan mode, subagents, slash commands
**Expert (Week 7-8):** Custom commands, hooks, memory system
**Master (Week 9-12):** CI/CD, MCP, enterprise features, optimization

## Tips for Success

1. **Start Simple** - Don't try to learn everything at once
2. **Be Hands-On** - Actually run the commands, don't just read
3. **Use the Checklist** - Track your progress systematically
4. **Experiment** - Try different approaches and models
5. **Read Claude's Explanations** - Don't just copy code, understand it
6. **Use `/cost`** - Monitor your token usage to optimize
7. **Customize** - Modify slash commands and hooks for your needs
8. **Share** - Teach others what you learn

## Getting Help

### Within Claude Code
```
/help
```

### Documentation
- Full docs: https://docs.claude.com/en/docs/claude-code
- This project's guides: `docs/LEARNING_GUIDE.md`

### Community
- GitHub Issues: https://github.com/anthropics/claude-code/issues
- Feedback: Report issues and suggestions

## Next Steps

1. **Right Now:** Run `claude` and try the first 3 commands above
2. **Today:** Complete "Your First Hour" section
3. **This Week:** Work through Phase 1 exercises
4. **This Month:** Follow the 12-week roadmap
5. **Ongoing:** Apply to real projects and share knowledge

## Success Metrics

You'll know you're making progress when you can:

- [ ] Start Claude Code without looking at docs
- [ ] Use file references naturally
- [ ] Create custom slash commands
- [ ] Fix bugs faster than before
- [ ] Generate tests automatically
- [ ] Integrate Claude into your workflow
- [ ] Help teammates learn Claude Code

Remember: **Becoming an expert takes practice.** Use Claude Code daily and work through the exercises systematically.

Ready? Let's start: `claude`

Happy Learning! 🚀
