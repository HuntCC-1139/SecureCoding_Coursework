# Module 4: Secure File and URL Handling Learning Notes

## Zero to Secure Coding Hero

### What Is This About?
When programs read files or connect to URLs, attackers try to trick them into accessing dangerous things. This module teaches you how to defend against those tricks.

---

## Part 1: Secure File Handling

### The Threat: Path Traversal (CWE-22)

**What's the problem?**
Attackers use special patterns like `..` to escape your safe directory. Example:
- You want users to read files in `/safe_documents/`
- Attacker requests: `../../etc/passwd` 
- Without validation, they access `/etc/passwd` instead

**How do we defend?**

1. **Create a sandbox** - Define ONE safe directory (e.g., `user.home/safe_documents/`)
2. **Validate input** - Reject file names containing:
   - `..` (go up directories)
   - `/` (absolute paths on Unix)
   - `\` (absolute paths on Windows)
3. **Check the result** - After combining paths, verify the final file is still inside the sandbox using **canonical paths**

### Canonical Paths Explained

A canonical path is the "true" path after resolving:
- Symlinks (shortcuts)
- Relative paths (`./`, `../`)
- Case variations

**Why use them?**
Attackers can hide traversal in symlinks or relative paths. `getCanonicalPath()` resolves ALL tricks, so you see the real file location.

```
Safe directory: /home/user/safe_documents
User requests: README.txt
Result: /home/user/safe_documents/README.txt âœ“ INSIDE - ALLOW

User requests: ../../../etc/passwd
Result: /etc/passwd âœ- OUTSIDE - DENY
```

### Implementation Pattern

```java
// 1. Define base directory
File safeDirectory = new File("/home/user/safe_documents");

// 2. Validate input
if (fileName.contains("..") || fileName.contains("/") || fileName.contains("\\")) {
    // REJECT - path traversal attempt
}

// 3. Combine safely
File requestedFile = new File(safeDirectory, fileName);

// 4. Verify with canonical paths
String safePath = safeDirectory.getCanonicalPath();
String filePath = requestedFile.getCanonicalPath();
if (!filePath.startsWith(safePath)) {
    // REJECT - file is outside sandbox
}

// 5. Only now read the file
```

---

## Part 2: Secure URL Handling

### The Threats

**Threat 1: Unsafe Protocols (CWE-95)**
- `ftp://` - File transfer (outdated, unencrypted)
- `file://` - Local file access (attacker reads your system files)
- `gopher://`, `telnet://` - Legacy protocols with exploits

**Threat 2: Malicious Hosts (CWE-601 - URL Redirection)**
- Attacker sends: `http://attacker.com/phishing`
- Your program connects and leaks data
- Or redirects users to phishing pages

### How Do We Defend?

1. **Protocol Whitelist** - Only allow `http` and `https`
2. **Host Whitelist** - Only connect to known, trusted domains
3. **Parse correctly** - Use Java's `URL` class (don't parse strings manually)

### Implementation Pattern

```java
// 1. Parse the URL
URL url = new URL(userInput); // throws MalformedURLException if invalid

// 2. Check protocol
String protocol = url.getProtocol();
if (!protocol.equals("http") && !protocol.equals("https")) {
    // REJECT - unsafe protocol
}

// 3. Check host against trusted list
String[] TRUSTED_DOMAINS = {"examples.com", "api.examples.com"};
String host = url.getHost();
boolean trusted = false;
for (String domain : TRUSTED_DOMAINS) {
    if (host.equalsIgnoreCase(domain)) {
        trusted = true;
        break;
    }
}
if (!trusted) {
    // REJECT - untrusted host
}

// 4. Only now proceed with the URL
```

---

## Key Security Principles

### 1. Input Validation (First Line of Defense)
- **Reject immediately** if input doesn't match expectations
- **Fail-fast** - don't continue processing bad data
- **Whitelist, don't blacklist** - allow ONLY known-good patterns

### 2. Least Privilege
- Run code in most restricted environment possible
- Sandbox file access to minimal required directory
- Only allow protocols/hosts you actually need

### 3. Canonicalization
- Resolve paths to their true form
- Prevents attackers hiding in symlinks or relative paths
- Always compare canonical forms, not raw strings

### 4. Explicit Whitelisting
- Protocol: Only `http` and `https`
- Host: List every trusted domain
- Better to deny legitimate request than allow one attack

---

## Common Pitfalls to Avoid

âŒ **String parsing instead of URL class**
- Don't: `if (userInput.startsWith("http"))`
- Do: `URL url = new URL(userInput); url.getProtocol()`

âŒ **Blacklisting instead of whitelisting**
- Don't: Reject only known-bad protocols (misses new ones)
- Do: Accept only known-good protocols

âŒ **Forgetting canonicalization**
- Don't: `if (filePath.startsWith(baseDir))`
- Do: `if (file.getCanonicalPath().startsWith(safe.getCanonicalPath()))`

âŒ **Trusting user input shape**
- Don't: Trust that `file.txt` is safe because it looks simple
- Do: Always validate and combine with `new File(safeDir, fileName)`

âŒ **Logging secrets**
- Don't: `System.out.println("User accessing: " + filePath)` (might be sensitive)
- Do: Log only what's necessary, sanitize paths in logs

---

## CWE References

- **CWE-22: Improper Limitation of a Pathname to a Restricted Directory** - Path traversal
- **CWE-95: Improper Neutralization of Directives in Dynamically Evaluated Code** - Code injection
- **CWE-601: URL Redirection to Untrusted Site (Open Redirect)** - URL manipulation
- **CWE-434: Unrestricted Upload of File with Dangerous Type** - File type validation

---

## Patterns to Reuse

- **Safe directory sandbox** - Create once, validate all file access against it
- **Canonical path verification** - Always use for file access checks
- **Protocol whitelist** - Copy/paste for any URL handling
- **Host whitelist** - Maintain list of trusted domains
- **Input validation first** - Always reject bad input before processing

---

*Notes: Secure file and URL handling is foundational. These patterns apply to APIs, uploads, downloads, and file servers. Master this, and you prevent entire categories of attacks.*
