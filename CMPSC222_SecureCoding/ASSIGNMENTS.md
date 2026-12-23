# CMPSC 222 - Course Overview

**Course:** Fundamentals of Secure Coding (Java)  
**Instructor:** [Your Instructor]  
**Semester:** Spring 2026

---

## Structure

Each week contains:
- **MODULE.md** â€” Assignment spec, learning objectives, threat model
- **Code/** â€” Completed Java implementation
- **Learning/** â€” Your notes on patterns, gaps, and security learnings

---

## Modules Completed

### [Week 1: Secure Coding, Integer Errors & Input Validation](Week1/MODULE.md)
**Status:** âœ… Complete | **Points:** 20/20  
Primary Learning: Allow-list validation, integer overflow prevention, bounded inputs
- **Code:** [Week1/Code/M1_Carson.java](Week1/Code/M1_Carson.java)
- **Notes:** [Week1/Learning/notes.md](Week1/Learning/notes.md)

---

### [Week 2: Buffer Overflow & Exception Handling](Week2/MODULE.md)
**Status:** âœ… Complete | **Points:** 20/20  
Primary Learning: Safe parsing, generic error messages, private logging
- **Code:** [Week2/Code/M2_Carson.java](Week2/Code/M2_Carson.java)
- **Notes:** [Week2/Learning/notes.md](Week2/Learning/notes.md)

---

### [Week 3: Encapsulation, Inheritance & Interface](Week3/MODULE.md)
**Status:** âœ… Complete | **Points:** 20/20  
Primary Learning: Encapsulation patterns, interface contracts, audit logging
- **Code:** [Week3/Code/M3_Carson.java](Week3/Code/M3_Carson.java)
- **Notes:** [Week3/Learning/notes.md](Week3/Learning/notes.md)

---

## Reusable Security Patterns

Across all modules so far:
- âœ… **Validated Input** (allow-list, bounded ranges)
- âœ… **Safe Arithmetic** (Math.multiplyExact, Long for money)
- âœ… **Exception Handling** (try/catch with logging, generic user messages)
- âœ… **Encapsulation** (private fields, validated setters)
- âœ… **Interface-Based Contracts** (enforce security rules)
- âœ… **Audit Logging** (safe summary, no secrets printed)

---

## Future Assignments
(Add as you complete them)

---

**Tip:** Pin MODULE.md to your sidebar for quick spec reference. Reference Learning/notes.md when designing new features.
