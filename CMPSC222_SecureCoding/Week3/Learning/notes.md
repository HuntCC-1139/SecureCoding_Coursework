# Module 3 Learning Notes

## Key Takeaways
- **Encapsulation** (private fields + validated setters) is foundational for security
- **Interfaces enforce contracts**â€”all implementations must comply, preventing silent security weakening
- **Inheritance reuses logic**, but subclasses can break security if not carefully constrained
- **Audit logs** should NEVER print sensitive data (passwords, tokens)
- **Validated setters** are your primary defense against invalid state

## Patterns to Reuse
- Interface-based validation policy (PasswordPolicy pattern)
- Private fields with public validated getters/setters
- Inheritance for shared validation (superclass encapsulation)
- Audit logs that track state without exposing secrets
- Throw exceptions early on invalid input (fail-fast)

## Common Pitfalls to Avoid
- âŒ Public fields (bypass all validation)
- âŒ Subclasses overriding security checks without final modifier
- âŒ Printing sensitive data in audit logs
- âŒ Missing null checks in setters
- âŒ Ignoring IllegalArgumentException from validation

## Security Links
- CWE-434: Unrestricted Upload of File with Dangerous Type
- CWE-522: Insufficiently Protected Credentials

---
*Add your reflections and specific lessons learned during implementation here.*
