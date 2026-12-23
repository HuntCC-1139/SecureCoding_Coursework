# Module 4: Secure File and URL Handling (20 pts)

**Status:** âœ… Complete  
**Code:** [Code/M4_Carson.java](Code/M4_Carson.java)  
**Learning:** [Learning/notes.md](Learning/notes.md)  
**Date:** April 20, 2026

---

## Learning Objectives
- Identify insecure file handling and insecure URL handling
- Explain why input validation is critical for security
- Apply input validation to file names and URLs
- Implement safer file access with path canonicalization
- Validate URLs before processing them

---

## Assignment Overview

Write a Java program demonstrating safe handling of both file paths and URLs through proper validation and whitelisting.

---

## Key Requirements

### Part 1: Short-Answer Questions (6 pts)
- **Q1** (2 pts): Why is input validation important in secure coding?
- **Q2** (2 pts): What is path traversal, and why is it dangerous?
- **Q3** (2 pts): Why should a program restrict URL access to trusted sources only?

### Part 2-Task 1: Secure File Handling (7 pts)
- Creates safe directory File object: 1 pt
- Prompts for file name: 1 pt
- Validates file name input (rejects `..`, `/`, `\`): 2 pts
- Uses canonical path verification to ensure file stays in safe directory: 2 pts
- Reads/displays file OR shows proper error message: 1 pt

### Part 2-Task 2: Secure URL Handling (7 pts)
- Prompts for URL: 1 pt
- Creates URL object correctly: 1 pt
- Validates protocol (only http/https allowed): 2 pts
- Validates trusted host/domain (whitelisted): 2 pts
- Displays URL details OR shows proper error message: 1 pt

---

## Security Concepts Demonstrated

### Path Traversal Prevention (CWE-22)
- Input validation to reject path traversal patterns
- Canonical path verification to prevent escape attempts
- Safe directory sandbox pattern

### URL/Protocol Validation (CWE-95, CWE-601)
- Protocol whitelisting (http/https only)
- Host whitelisting (trusted domains list)
- Rejection of unsafe protocols (ftp, file, etc.)

### Input Validation Principles
- **Whitelist approach** - Allow only known-good patterns
- **Fail-fast** - Reject invalid input immediately
- **Explicit bounds** - Define safe directory, trusted hosts

---

## Implementation Highlights

**Secure File Access Pattern:**
```java
1. Define safe base directory
2. Validate user input (reject traversal sequences)
3. Combine paths using File constructor
4. Verify result with canonical path check
5. Only then read the file
```

**Secure URL Access Pattern:**
```java
1. Parse URL using URL class
2. Validate protocol against whitelist
3. Validate host against trusted domain list
4. Only then process the URL
```

---

## Running the Program

```bash
javac M4_Carson.java
java M4_Carson
```

The program will:
1. Prompt for a file name to read from the safe directory
2. Prompt for a URL to validate
3. Display contents/details only if validation passes
4. Show error messages for any security violations

---

## Key Takeaways

âœ… Always validate input before using it  
âœ… Use canonicalization for file path safety  
âœ… Whitelist, don't blacklist  
âœ… Sandbox file access to minimal required directory  
âœ… Never trust user-provided paths or URLs  

---

## References

- CWE-22: Path Traversal
- CWE-95: Improper Neutralization of Directives
- CWE-601: URL Redirection to Untrusted Site
- OWASP Top 10: A01 - Broken Access Control, A03 - Injection
