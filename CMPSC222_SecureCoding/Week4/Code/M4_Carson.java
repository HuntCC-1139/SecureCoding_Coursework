import java.io.*;
import java.net.URL;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.Scanner;

/*
    Main header
    M4-Carson.java
    CMPSC222  Module 4 Assignment
    Secure File and URL Handling
 */


//-------------------------------------------
// Part 1: Short-Answer Questions
//-------------------------------------------

// Q1: 
// 
// Input validation is critical in secure coding because it prevents attackers from injecting malicious
// data. Without validation, untrusted user input can be exploited for path traversal,
// SQL injection, command injection, and other attacks. 

// Q2:
// 
// Path traversal is when an attacker uses sequences like ".." to navigate outside the
// intended directory and access restricted files. It's dangerous because it bypasses
// access controls, allowing unauthorized reading/modification of sensitive files or
// execution of privileged code.

// Q3:
// 
// Restricting URL access to trusted sources prevents malicious redirects, prevents connections to
// hostile servers, and blocks exploitation of unsafe protocols (ftp, file). Whitelisting
// trusted domains ensures only intended external resources are accessed.

//-------------------------------------------
// Part 2: Secure Java Programming
//-------------------------------------------

public class M4_Carson {

    // Define trusted domains for URL validation
    private static final String[] TRUSTED_DOMAINS = {
        "examples.com",
        "www.examples.com",
        "api.examples.com"
    };

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Module 4: Secure File and URL Handling ===\n");

        //  Secure File Handling
        performSecureFileHandling(input);

        System.out.println("\n" + "=".repeat(50) + "\n");

        //  Secure URL Handling
        performSecureURLHandling(input);

        input.close();
    }

    /*
        Secure File Handling
       safe file access with path validation and canonicalization
     */
    private static void performSecureFileHandling(Scanner input) {
        System.out.println("--- Task 1: Secure File Handling ---");

        // Create a safe base directory
        String baseDir = System.getProperty("user.home") + File.separator + "safe_documents";
        File safeDirectory = new File(baseDir);

        // Ensure base directory exists for demo purposes
        if (!safeDirectory.exists()) {
            safeDirectory.mkdirs();
            createSampleFile(safeDirectory);
        }

        System.out.print("Enter a file name to read: ");
        String fileName = input.nextLine();

        // Validate file name: reject .., /, \
        if (!validateFileName(fileName)) {
            System.out.println("ERROR: Invalid file name. File names cannot contain '..', '/', or '\\'");
            return;
        }

        // Combine safe directory with user's file name
        File requestedFile = new File(safeDirectory, fileName);

        // Use canonical path check to ensure file is within safe directory
        if (!isFileInSafeDirectory(safeDirectory, requestedFile)) {
            System.out.println("ERROR: Access denied. Requested file is outside the safe directory.");
            return;
        }

        // If file is valid and allowed, read and display contents
        if (requestedFile.exists() && requestedFile.isFile()) {
            System.out.println("\n--- File Contents ---");
            try (BufferedReader reader = new BufferedReader(new FileReader(requestedFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.out.println("ERROR: Could not read file - " + e.getMessage());
            }
        } else {
            System.out.println("ERROR: File not found or is not accessible.");
        }
    }

    /*
        Validates file name to reject path traversal attempts
        @param fileName the file name to validate
        @return true if valid, false if contains dangerous patterns

     */
    private static boolean validateFileName(String fileName) {
        // Reject empty file names
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }

        // Reject file names containing path traversal sequences
        if (fileName.contains("..") || fileName.contains("/") || fileName.contains("\\")) {
            return false;
        }

        return true;
    }

    /*
      Checks if a file is contained within the safe directory using canonical paths
      @param safeDirectory the safe base directory
      @param file the file to check
      @return true if file is within safe directory, false otherwise
     
      */
    private static boolean isFileInSafeDirectory(File safeDirectory, File file) {
        try {
            // Get canonical paths to resolve any symlinks or relative paths
            String safePath = safeDirectory.getCanonicalPath();
            String filePath = file.getCanonicalPath();

            // Ensure the file path starts with the safe directory path
            return filePath.startsWith(safePath + File.separator) || filePath.equals(safePath);
        } catch (IOException e) {
            // If we can't resolve paths safely, deny access
            return false;
        }
    }

    /*
      Creates a sample file for demonstration purposes

     */
    private static void createSampleFile(File directory) {
        try {
            File sampleFile = new File(directory, "sample.txt");
            try (FileWriter writer = new FileWriter(sampleFile)) {
                writer.write("This is a secure sample file.\n");
                writer.write("You can only access files in this directory.\n");
                writer.write("Path traversal attempts will be blocked.\n");
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not create sample file: " + e.getMessage());
        }
    }

    /*
      Task 2: Secure URL Handling
      Demonstrates safe URL validation and trusted domain checking

     */
    private static void performSecureURLHandling(Scanner input) {
        System.out.println("--- Task 2: Secure URL Handling ---");

        System.out.print("Enter a URL: ");
        String urlString = input.nextLine();

        // Create URL object
        URL url;
        try {
            url = new URL(urlString);
        } catch (MalformedURLException e) {
            System.out.println("ERROR: Invalid URL format - " + e.getMessage());
            return;
        }

        // Validate protocol (only http or https allowed)
        if (!isProtocolSafe(url.getProtocol())) {
            System.out.println("ERROR: Unsafe protocol '" + url.getProtocol() + "'. Only 'http' and 'https' are allowed.");
            return;
        }

        // Validate host is from trusted domains
        if (!isTrustedHost(url.getHost())) {
            System.out.println("ERROR: Host '" + url.getHost() + "' is not in the trusted domain list.");
            return;
        }

        // If valid and trusted, display URL details
        System.out.println("\n--- URL Details ---");
        System.out.println("Protocol: " + url.getProtocol());
        System.out.println("Host: " + url.getHost());
        System.out.println("Full URL: " + url.toString());
    }

    /*
        Checks if a protocol is safe (only http and https allowed)
        @param protocol the protocol to validate
        @return true if safe, false otherwise
     */
    private static boolean isProtocolSafe(String protocol) {
        return protocol != null && 
               (protocol.equalsIgnoreCase("http") || 
                protocol.equalsIgnoreCase("https"));
    }

    /*
        Checks if a host is in the trusted domains list
        @param host the host to validate
        @return true if trusted, false otherwise
        
     */
    private static boolean isTrustedHost(String host) {
        if (host == null || host.isEmpty()) {
            return false;
        }

        // Check exact match and case-insensitive matching
        for (String trustedDomain : TRUSTED_DOMAINS) {
            if (host.equalsIgnoreCase(trustedDomain)) {
                return true;
            }
        }

        return false;
    }
}
