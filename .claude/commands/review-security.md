---
description: Perform comprehensive security review of the codebase
model: sonnet
allowed-tools: [Read, Grep, Bash]
---

# Security Review Task

Perform a comprehensive security audit of this Java application. Focus on:

1. **Authentication & Authorization**
   - Review JWT implementation in `@src/main/java/com/example/auth/`
   - Check for proper password hashing
   - Verify session management

2. **Input Validation**
   - Scan all API endpoints for input validation
   - Check for SQL injection vulnerabilities
   - Look for XSS vulnerabilities

3. **Sensitive Data**
   - Search for hardcoded credentials or API keys
   - Review logging to ensure no sensitive data is logged
   - Check for proper encryption of sensitive data

4. **Dependencies**
   - !mvn dependency:tree | grep -i "vulnerable\|cve" || echo "Run: mvn dependency-check:check"

5. **Common Vulnerabilities**
   - Check OWASP Top 10 vulnerabilities
   - Review error handling for information leakage
   - Verify CORS configuration

Provide a detailed report with:
- Severity levels (Critical, High, Medium, Low)
- Specific file locations and line numbers
- Recommended fixes
- Code examples for remediation

**Output Format**: Markdown with sections for each vulnerability type.
