/*  
    Main header
    M1-Carson.java
    CMPSC222  Module 1 Assignment
    Secure Coding, Integer Errors, and Input Validation
*/ 

//-------------------------------------------------------
// Part 1: Short-Answer Question
//-------------------------------------------------------
//Q1: Input validation ensures user input is correct, safe, and expected. Allow lists are preferred because they only accept known safe values, reducing missed malicious input that block lists might overlook from a user integrity perspective.
//Q2: Integer overflow is an error that can negatively affect money calculations by causing values to wrap around, leading to incorrect results and potential security vulnerabilities. 
//    For example, if a calculation exceeds the maximum value of an integer, it can wrap around to a negative number, resulting in inaccurate financial data and potential exploitation by attackers.




//-------------------------------------------------------
// Part 2 to 4: Java Programming
//-------------------------------------------------------


/*
Scenario:
Youâ€™re helping a campus â€œEvent Ticketingâ€ system. The program collects user input (ticket price,
quantity, and user age), calculates totals, and applies simple rules. Your job is to make the
program safe, robust, and resistant to common input-related bugs.
*/



import java.util.Scanner;

public class M1_Carson {



//--------------------------------------------------------
// Part 2: Secure Input Validation Utilities
//--------------------------------------------------------


//Q1: static int readIntInRange(Scanner sc, String prompt, int min, int max
public static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("Value must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }



//Q2: static long readLongInRange(Scanner sc, String prompt, long min, long max)
 public static long readLongInRange(Scanner sc, String prompt, long min, long max) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            try {
                long value = Long.parseLong(input);
                if (value < min || value > max) {
                    System.out.println("Value must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a long integer.");
            }
        }
    }



//Q3: static String readMenuChoice(Scanner sc, String prompt, String[] allowed)
public static String readMenuChoice(Scanner sc, String prompt, String[] allowed) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            String normalized = input.toUpperCase();

            for (String a : allowed) {
                if (normalized.equals(a.toUpperCase())) {
                    return a.toUpperCase();
                }
            }

            System.out.println("Invalid choice. Allowed options are:");
            for (String a : allowed) {
                System.out.println(" - " + a);
            }
        }
    }


    // ---------------------------------------------------------
    // Part 3: Integer Errors: Safe Total Cost Calculation
    // ---------------------------------------------------------

 public static long safeMultiplyToLong(long a, long b) {
        return Math.multiplyExact(a, b); // throws ArithmeticException if overflow
    }

    // ---------------------------------------------------------
    // Part 4: Input Validation Rules in a Mini-Workflow 
    // ---------------------------------------------------------



public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] allowedTypes = {"STUDENT", "ADULT", "SENIOR"};

        long priceCents = readLongInRange(sc,
                "Enter ticket price in cents (100â€“5000): ",
                100, 5000);

        int qty = readIntInRange(sc,
                "Enter quantity (1â€“100000): ",
                1, 100000);

        long subtotalCents = 0;

        try {
            subtotalCents = safeMultiplyToLong(priceCents, qty);
        } catch (ArithmeticException e) {
            System.out.println("ERROR: Integer overflow occurred during cost calculation.");
            System.out.println("Program will exit safely.");
            return;
        }

    // Q1: Ask for ticket type using allow-list
        String type;
        int age;

        while (true) {
            type = readMenuChoice(sc,
                    "Enter ticket type (STUDENT, ADULT, SENIOR): ",
                    allowedTypes);

    // Q2: Ask for age )range 0 to 120)
            age = readIntInRange(sc,
                    "Enter age (0â€“120): ",
                    0, 120);

            boolean valid = true;
    
    // Q3: Apply business rules
            if (type.equals("STUDENT") && (age < 16 || age > 120)) {
                System.out.println("STUDENT tickets require age 16â€“120.");
                valid = false;
            }

            if (type.equals("SENIOR") && (age < 55 || age > 120)) {
                System.out.println("SENIOR tickets require age 55â€“120.");
                valid = false;
            }

            if (valid) break;

            System.out.println("Please re-enter ticket type and age.");
        }

        // Final Output
        System.out.println("\n--- Receipt ---");
        System.out.println("Type: " + type);
        System.out.println("Age: " + age);
        System.out.printf("Price: $%.2f%n", priceCents / 100.0);
        System.out.println("Quantity: " + qty);
        System.out.printf("Subtotal: $%.2f%n", subtotalCents / 100.0);

        sc.close();
    }


    }



