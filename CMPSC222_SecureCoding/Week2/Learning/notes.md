# Module 2 Learning Notes

## Key Takeaways
- **Java has managed memory**, so classic buffer overflows aren't a vector, but bounds checking still matters
- **Generic error messages** prevent information leaks (don't expose internals)
- **Logging happens privately**â€”never leak sensitive data in either logs or user output
- **CSV parsing** needs careful field extraction (use `split()` with proper limits)
- **Regex validation** (`matches()`) is safer than manual character checking

## Patterns to Reuse
- Try/catch with logging for parsing failures
- Bounds checking on string lengths
- Regex for allowed character sets
- Private logging + generic user messages
- Structured input parsing (CSV-like)

## Common Pitfalls to Avoid
- âŒ Truncating input without considering attack context
- âŒ Exposing full exceptions to users
- âŒ Logging passwords or sensitive fields
- âŒ Failing without graceful recovery

## Security Links
- CWE-120: Buffer Copy Without Checking Size
- CWE-209: Information Exposure Through an Error Message

---
*Add your reflections and specific lessons learned during implementation here.*
