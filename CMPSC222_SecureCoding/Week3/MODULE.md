# Module 3: Encapsulation, Inheritance & Interface (20 pts)

**Status:** âœ… Complete  
**Code:** [Code/M3_Carson.java](Code/M3_Carson.java)  
**Date:** April 11, 2026

---

## Learning Objectives
- Use encapsulation to protect data (private fields + validated setters)
- Use inheritance to reuse code safely
- Use an interface to enforce a security rule (password policy)

---

## Key Requirements

### Part 1: Short-Answer Questions (6 pts)
- **Q1**: Explain how encapsulation improves security + risks of public fields
- **Q2**: Describe 1 security benefit & 1 risk of inheritance (code-focused)
- **Q3**: Why interfaces are useful for security rules + how they reduce mistakes

### Part 2: Java Programming (14 pts)

**PasswordPolicy Interface**
- `boolean isValid(String password)`
- `String rules()`

**BasicPasswordPolicy Implementation**
- Length >= 8
- At least 1 uppercase letter
- At least 1 digit

**Account Superclass (Private Encapsulation)**
- Private: username, password, policy
- setUsername: reject null/blank, min 4 chars
- setPassword: enforce PasswordPolicy
- audit(): returns safe summary (NO password printed)
  - Format: `username=<name>, type=<class>, passwordSet=true/false`

**Subclasses**
- StudentAccount: studentId (exactly 7 digits)
- AdminAccount: adminCode (min 4 characters)

**Main Flow**
- Create PasswordPolicy object
- Prompt user for account type (1=Student, 2=Admin)
- Get username, role-specific field, password
- Exit on invalid input with clear error
- Print success message + audit()

---

## Security Patterns to Reuse
- âœ… PasswordPolicy interface for enforcing validation rules
- âœ… Encapsulation with validated setters for data protection
- âœ… Inheritance for shared validation logic
- âœ… Audit logs that never expose sensitive data

---

## Threat Model
- **CWE-434**: Unrestricted Upload of File with Dangerous Type
- **CWE-347**: Improper Verification of Cryptographic Signature
- **CWE-522**: Insufficiently Protected Credentials

---

## Grading Checklist
- [ ] (4 pts) Encapsulation: private fields + validation; no password printed
- [ ] (3 pts) Interface: PasswordPolicy + BasicPasswordPolicy working
- [ ] (3 pts) Inheritance: Account superclass + 2 subclasses with field validation
- [ ] (2 pts) Program flow: correct prompts, error handling, success message
- [ ] (2 pts) Output quality: AUDIT: line, clear errors, matches spec
