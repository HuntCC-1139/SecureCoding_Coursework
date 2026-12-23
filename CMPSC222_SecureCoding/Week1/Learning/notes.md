# Module 1 Learning Notes

## Key Takeaways
- **Allow-list validation** beats block-list (less error-prone)
- **Integer overflow** is real even in Javaâ€”use `Math.multiplyExact()`
- **Bounded inputs** (min/max) prevent many attacks
- **Business rules checked post-validation** ensure consistency

## Patterns to Reuse
- Scanner loop with try/catch for parsing
- Regex validation for character constraints
- Safe multiplication for financial calculations
- Menu-driven input with allowed choices array

## Common Pitfalls to Avoid
- âŒ Trusting user input without bounds checking
- âŒ Using Integer instead of Long for money
- âŒ Catching exceptions without logging or retrying
- âŒ Block-list validation (too many edge cases)

## Security Links
- CWE-190: Integer Overflow
- CWE-20: Improper Input Validation

---
*Add your reflections and specific lessons learned during implementation here.*
