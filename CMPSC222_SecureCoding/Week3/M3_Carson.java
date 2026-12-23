// ===========================================================
// CMPSC222 Module 3 Assignment: Encapsulation, Inheritance
//   & Interface (20 pts)
// Name: [Carson Hunt]
// Date: [4/11/2026]
// ===========================================================

//-------------------------------------------
// Part 1: Short-Answer Questions:
//-------------------------------------------
//Q1: Encapsulation improves security by hiding internal data behind private fields
// and controlling access through validated setters. If fields are public, any code
// can assign invalid or malicious values directly, bypassing validation and
// breaking data integrity.
//
//Q2: Inheritance lets subclasses reuse secure validation logic from a parent class,
// such as password checking, reducing duplicated code. However, a subclass could
// override a secure method with an insecure implementation, silently weakening
// protections without any compiler warning.
//
//Q3: An interface defines a contract that all implementations must fulfill, ensuring
// every password validator enforces the required checks consistently. When rules
// change, updating the interface forces all classes to adapt, preventing forgotten
// or inconsistent validation across the codebase.

import java.util.Scanner;

// ----- 1) PasswordPolicy Interface -----
interface PasswordPolicy {
    boolean isValid(String password);
    String rules();
}

// ----- 2) BasicPasswordPolicy -----
class BasicPasswordPolicy implements PasswordPolicy {

    @Override
    public boolean isValid(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        boolean hasUppercase = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }
        return hasUppercase && hasDigit;
    }

    @Override
    public String rules() {
        return "Password must be at least 8 characters, contain at least 1 uppercase letter and 1 digit.";
    }
}

// ----- 3) Account Superclass (Encapsulation) -----
class Account {
    private String username;
    private String password;
    private PasswordPolicy policy;

    public Account(PasswordPolicy policy) {
        this.policy = policy;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or blank.");
        }
        if (username.length() < 4) {
            throw new IllegalArgumentException("Username must be at least 4 characters.");
        }
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (!policy.isValid(password)) {
            throw new IllegalArgumentException("Invalid password. " + policy.rules());
        }
        this.password = password;
    }

    public PasswordPolicy getPolicy() {
        return policy;
    }

    public String audit() {
        return "username=" + username
             + ", type=" + this.getClass().getSimpleName()
             + ", passwordSet=" + (password != null && !password.isEmpty());
    }
}

// ----- 4a) StudentAccount Subclass -----
class StudentAccount extends Account {
    private String studentId;

    public StudentAccount(PasswordPolicy policy) {
        super(policy);
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || !studentId.matches("\\d{7}")) {
            throw new IllegalArgumentException("Student ID must be exactly 7 digits.");
        }
        this.studentId = studentId;
    }
}

// ----- 4b) AdminAccount Subclass -----
class AdminAccount extends Account {
    private String adminCode;

    public AdminAccount(PasswordPolicy policy) {
        super(policy);
    }

    public String getAdminCode() {
        return adminCode;
    }

    public void setAdminCode(String adminCode) {
        if (adminCode == null || adminCode.length() < 4) {
            throw new IllegalArgumentException("Admin code must be at least 4 characters.");
        }
        this.adminCode = adminCode;
    }
}

// ----- 5) Main Class -----
public class M3_Carson {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordPolicy policy = new BasicPasswordPolicy();

        System.out.println("Choose account type: 1) Student  2) Admin");
        String choice = scanner.nextLine().trim();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Error: Invalid choice. Exiting.");
            scanner.close();
            return;
        }

        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        Account account;

        try {
            if (choice.equals("1")) {
                StudentAccount student = new StudentAccount(policy);
                student.setUsername(username);

                System.out.print("Enter student ID (7 digits): ");
                String studentId = scanner.nextLine().trim();
                student.setStudentId(studentId);

                account = student;
            } else {
                AdminAccount admin = new AdminAccount(policy);
                admin.setUsername(username);

                System.out.print("Enter admin code (4+ characters): ");
                String adminCode = scanner.nextLine().trim();
                admin.setAdminCode(adminCode);

                account = admin;
            }

            System.out.println("Password rules: " + policy.rules());
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            account.setPassword(password);

            System.out.println("\nAccount created successfully!");
            System.out.println("AUDIT: " + account.audit());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Exiting.");
        } finally {
            scanner.close();
        }
    }
}
