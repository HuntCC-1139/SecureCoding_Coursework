/* 
    main header
    M6_Carson.java
    CMPSC222  Module 6 Assignment
    Hash & Salt 
 */

//-------------------------------------------
// Part 1: Short-Answer Questions
//-------------------------------------------

// Q1:What is the purpose of hashing a password instead of storing it as plain text? 
//
// Hashing protects passwords by converting them into a one way, irreversible value.
// If an attacker steals the database, they cannot recover the original password.
// Storing plain text passwords is dangerous because anyone with access could read
// every userâ€™s password immediately.

// Q2:What is a salt, and why is it important when storing passwords? 
//
// A salt is a random value added to a password before hashing. It ensures that
// identical passwords do not produce identical hashes. Salts prevent attackers
// from using precomputed lookup tables or rainbow tables to reverse hashes.

// Q3:Why is salted hashing more secure than using a simple hash alone?
// 
// Salted hashing is more secure because each password receives a unique random
// salt, forcing attackers to crack each hash individually. Without salts, two
// users with the same password would have identical hashes, making attacks much
// faster and easier.

//-------------------------------------------
// Part 2: Java Program â€“ Password Manager
//-------------------------------------------

import java.io.*;
import java.sql.*;
import java.util.*;
import java.security.*;
import java.util.Base64;

public class M6_Carson {

    public static class PasswordManager {

        private ArrayList<String> passwords = new ArrayList<>();

        
        // Load passwords from text file
        
        void loadPasswords(String filename) {
            try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        passwords.add(line.trim());
                    }
                }
            } catch (Exception e) {
                System.out.println("Error loading passwords: " + e.getMessage());
            }
        }

       
        // Generate a 16â€‘byte random salt (Base64)
        
        String generateSalt() {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            return Base64.getEncoder().encodeToString(salt);
        }

        
        // Hash password + salt using SHAâ€‘256
        
        String hashPassword(String password, String salt) {
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                md.update(Base64.getDecoder().decode(salt));
                byte[] hashed = md.digest(password.getBytes());
                return Base64.getEncoder().encodeToString(hashed);
            } catch (Exception e) {
                return null;
            }
        }

        
        // Add password to DB (only if not already stored)
        
        void addPasswordToDatabase(String password) {
            if (passwordExists(password)) {
                return; // already stored
            }

            String salt = generateSalt();
            String hash = hashPassword(password, salt);

            try (Connection conn = DriverManager.getConnection(
                    "jdbc:ucanaccess://Passwords.accdb")) {

                String sql = "INSERT INTO Passwords (salt, passwordHash) VALUES (?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, salt);
                pstmt.setString(2, hash);
                pstmt.executeUpdate();

            } catch (Exception e) {
                System.out.println("DB insert error: " + e.getMessage());
            }
        }

        
        // Check if entered password matches any salted hash in DB
        
        boolean passwordExists(String password) {
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:ucanaccess://Passwords.accdb")) {

                String sql = "SELECT salt, passwordHash FROM Passwords";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery();

                while (rs.next()) {
                    String salt = rs.getString("salt");
                    String storedHash = rs.getString("passwordHash");

                    String attemptHash = hashPassword(password, salt);

                    if (attemptHash != null && attemptHash.equals(storedHash)) {
                        return true;
                    }
                }

            } catch (Exception e) {
                System.out.println("DB lookup error: " + e.getMessage());
            }
            return false;
        }
    }

    
    // Main Menu
    
    public static void main(String[] args) {

        PasswordManager pm = new PasswordManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nPassword Manager System:");
            System.out.println("1) Load Passwords to DB");
            System.out.println("2) Verify Password");
            System.out.println("3) Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    pm.loadPasswords("passwords.txt");
                    for (String p : pm.passwords) {
                        pm.addPasswordToDatabase(p);
                    }
                    System.out.println("Loading completed.");
                    break;

                case "2":
                    System.out.print("Enter a password attempt: ");
                    String attempt = sc.nextLine();

                    if (pm.passwordExists(attempt)) {
                        System.out.println("Entered password exists!");
                    } else {
                        System.out.println("No match found.");
                    }
                    break;

                case "3":
                    System.out.println("Program ended.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
