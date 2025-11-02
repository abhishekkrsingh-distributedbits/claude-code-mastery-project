---
description: Pre-deployment checklist and validation
model: haiku
---

# Deployment Readiness Check

Run comprehensive pre-deployment checks for $ARGUMENTS environment.

## Checklist

### 1. Build & Tests
- !mvn clean package
- Verify all tests pass
- Check test coverage meets threshold

### 2. Code Quality
- Run linting: !mvn checkstyle:check
- Security scan: !mvn dependency-check:check
- Check for TODO/FIXME comments: !grep -r "TODO\|FIXME" src/ || echo "No pending TODOs"

### 3. Configuration
- Verify environment-specific configs exist
- Check no hardcoded credentials
- Validate database migration scripts

### 4. Documentation
- Verify README.md is up to date
- Check API documentation exists
- Ensure CHANGELOG.md is updated

### 5. Dependencies
- Check for outdated dependencies: !mvn versions:display-dependency-updates
- Verify no snapshot dependencies for production

### 6. Performance
- Check for performance regressions
- Verify resource limits are configured
- Review logging levels

### 7. Rollback Plan
- Document rollback procedure
- Verify backup exists
- Test rollback in staging

Generate a deployment report with:
- ✅ Passed checks
- ❌ Failed checks
- ⚠️ Warnings
- 📋 Action items before deployment
