/*  
    Main header
    M2-Carson.java
    CMPSC222  Module 2 Assignment
    Buffer Overflow & Exception Handling
*/ 

//-------------------------------------------
// Part 1: Short-Answer Question:  
//-------------------------------------------

//Q1: 
//Java prevents classic buffer overflows through automatic bounds checking and managed memory. 
//However, poor bounds handling in arrays or substring operations can still cause security issues.

//Q2: 
//Truncating user input can hide malicious payloads or change meaning. 
//For example, truncating â€œadmin_overrideâ€ to â€œadminâ€ may accidentally grant elevated privileges to a user guessing defualt credentials.

//Q3: 
//Use generic error messages to avoid leaking internal details, and log full exceptions privately. 
//Also ensure exceptions do not break program flow by safely handling all parsing failures.


//-------------------------------------------
// Part 2: Java Programming: Safe Account Registration Parser:
//-------------------------------------------



import java.util.Scanner;
import java.util.logging.*;

public class M2_Carson {

    // Logger for behind-the-scenes debugging
    private static final Logger logger = Logger.getLogger("RegistrationLogger");

    public static void main(String[] args) {

        // Prompt and Read Input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter record (username,age,bio): ");

        String line = sc.nextLine();

        //Split Inmput Safely 
        try {
            String[] parts = line.split(",", -1);

        //Check Field Count
            if (parts.length < 2) {
                System.out.println("Invalid input: missing required fields");
                return;
            }

        //Extract Fields 
            String username = parts[0].trim();
            String ageStr   = parts[1].trim();
            String bio      = (parts.length >= 3) ? parts[2].trim() : "";

            // Username validation
            if (username.isEmpty()) {
                System.out.println("Invalid input: username required");
                return;
            }
            if (username.length() < 3 || username.length() > 20) {
                System.out.println("Invalid input: username must be 3â€“20 characters");
                return;
            }
            if (!username.matches("[A-Za-z0-9_]+")) {
                System.out.println("Invalid input: username contains invalid characters");
                return;
            }

            // Age validation using Try/Catch 
            int age;
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException ex) {
                logger.log(Level.SEVERE, "Age parsing error", ex);
                System.out.println("Invalid input: age must be an integer");
                return;
            }

            if (age < 13 || age > 120) {
                System.out.println("Invalid input: age must be 13â€“120");
                return;
            }

            // Bio validation
            if (bio.length() > 120) {
                System.out.println("Invalid input: bio exceeds 120 characters");
                return;
            }

            // Checking if all is valid for Successful Output
            System.out.println("Registration accepted:");
            System.out.println("Username: " + username);
            System.out.println("Age: " + age);
            System.out.println("Bio: " + bio);

            // Catch-all Exception Handler for any unexpected issues
        } catch (Exception ex) {
            // Log full details, For when an error occurs, show safe message
            logger.log(Level.SEVERE, "Unexpected error", ex);
            System.out.println("Invalid input: unexpected error occurred");
        }
    }
}


