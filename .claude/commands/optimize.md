---
description: Analyze and optimize code performance
model: sonnet
allowed-tools: [Read, Grep, Bash]
---

# Performance Optimization Task

Analyze the codebase for performance optimization opportunities.

## Analysis Areas

1. **Database Operations**
   - Look for N+1 query problems
   - Check for missing indexes
   - Review transaction boundaries
   - Identify opportunities for batch operations

2. **Memory Usage**
   - Find potential memory leaks
   - Check for unnecessary object creation
   - Review collection usage
   - Identify caching opportunities

3. **Algorithm Efficiency**
   - Review time complexity of algorithms
   - Look for redundant loops
   - Check for unnecessary String concatenation
   - Identify recursive methods that could be iterative

4. **Resource Management**
   - Verify proper closing of streams/connections
   - Check for thread pool configuration
   - Review file I/O operations

5. **Concurrency**
   - Identify thread-safety issues
   - Look for synchronization bottlenecks
   - Check for proper use of concurrent collections

## Deliverables

For each optimization opportunity, provide:
- Current code snippet with file location
- Performance impact (High/Medium/Low)
- Optimized version
- Explanation of improvement
- Estimated performance gain

Use profiling data if available: !jconsole || echo "Run with profiler for detailed metrics"
