# Module 2: Buffer Overflow & Exception Handling (20 pts)

**Status:** âœ… Complete  
**Code:** [Code/M2_Carson.java](Code/M2_Carson.java)  
**Date:** Week 2

---

## Learning Objectives
- Understand buffer overflow concepts (Java vs. C context)
- Learn safe exception handling without leaking sensitive info
- Parse structured input (CSV-like) safely
- Log errors securely while providing safe output

---

## Key Requirements

### Part 1: Short-Answer Questions (6 pts)
- **Q1**: How does Java prevent buffer overflow? What still poses risks?
- **Q2**: Why is truncation dangerous? (Examples with privilege escalation)
- **Q3**: Design error handling that's secure (no info leaks) + maintains flow

### Part 2: Java Programming (14 pts)

**Scenario:** Account Registration Parser
- Parse comma-separated input: `username,age,bio`
- Validate each field safely
- Log errors privately; show generic messages to user

**Deliverables:**
1. Safe CSV parsing with bounds checking
2. Username validation (3â€“20 chars, alphanumeric + underscore only)
3. Age parsing & range validation (13â€“120)
4. Bio truncation (max 120 chars) without hiding attacks
5. Exception handling that logs details but shows generic errors
6. Logger setup for debugging without exposing secrets

---

## Input Validation Rules
- **Username**: 3â€“20 chars, `[A-Za-z0-9_]` only
- **Age**: Integer, 13â€“120
- **Bio**: Optional, max 120 chars
- **Error Handling**: Always fail safely; log full details behind scenes

---

## Security Patterns to Reuse
- âœ… Structured input parsing with bounds checks
- âœ… Regex validation for character constraints
- âœ… Try/catch for parsing failures with logging
- âœ… Generic error messages to prevent info leaks
- âœ… Private logging of full exceptions

---

## Threat Model
- **CWE-120**: Buffer Copy without Checking Size
- **CWE-131**: Incorrect Byte Count
- **CWE-209**: Information Exposure Through an Error Message

---

## Grading Checklist
- [ ] CSV parsing handles missing/extra fields correctly
- [ ] Username, age, bio all validated per spec
- [ ] Exceptions caught and logged; user sees generic message
- [ ] No password or sensitive data in error output
- [ ] Output format matches spec (Registration accepted / errors)
