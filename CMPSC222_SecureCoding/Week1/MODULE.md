# Module 1: Secure Coding, Integer Errors, and Input Validation (20 pts)

**Status:** âœ… Complete  
**Code:** [Code/M1_Carson.java](Code/M1_Carson.java)  
**Date:** Week 1

---

## Learning Objectives
- Understand input validation and allow-list vs. block-list approaches
- Identify and prevent integer overflow vulnerabilities
- Build reusable validation utilities
- Apply business rules safely to validated inputs

---

## Key Requirements

### Part 1: Short-Answer Questions (6 pts)
- **Q1**: Explain input validation importance + allow-list vs. block-list
- **Q2**: Describe integer overflow risks in financial calculations
- **Q3**: Design safe total cost calculation without overflow

### Part 2-4: Java Programming (14 pts)

**Scenario:** Event Ticketing System
- Collect ticket price, quantity, age
- Calculate totals safely
- Apply business rules (age restrictions per ticket type)

**Deliverables:**
1. `readIntInRange()` - Bounded integer input validation
2. `readLongInRange()` - Bounded long input validation (for money)
3. `readMenuChoice()` - Allow-list menu validation
4. `safeMultiplyToLong()` - Overflow-safe multiplication
5. Main workflow that ties everything together

**Input Ranges:**
- Price: 100â€“5000 cents
- Quantity: 1â€“100,000
- Age: 0â€“120
- Ticket Types: STUDENT (16â€“120), ADULT, SENIOR (55â€“120)

---

## Security Patterns to Reuse
- âœ… Allow-list validation over block-list
- âœ… Bounded input checking (min/max)
- âœ… Exception handling for parse failures
- âœ… Safe arithmetic with `Math.multiplyExact()`
- âœ… Business rule enforcement with validated data

---

## Threat Model
- **CWE-190**: Integer Overflow
- **CWE-20**: Improper Input Validation
- **CWE-125**: Out-of-bounds Read

---

## Grading Checklist
- [ ] Input validators work and reject out-of-range values
- [ ] Integer overflow safely caught and handled
- [ ] Menu choices validated against allow-list
- [ ] Business rules applied correctly per ticket type
- [ ] Output matches spec format (receipt)
