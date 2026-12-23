import java.sql.*;
import java.util.Scanner;

/* 
    
    main header
    M5_Carson.java
    CMPSC222  Module 5 Assignment
    SQL Injection 
 */

public class M5_Carson {
    
    // ============================================================================
    // PART 1: IDENTIFY THE SECURITY PROBLEM 
    // ============================================================================
    
    /*
                 code example

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product ID: ");
        String productId = sc.nextLine();

        String query = "SELECT * FROM products WHERE product_id = " + productId;
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

    */


     // Q1: 
     // What is unsafe about this code?
     // The code directly links user input productId into the SQL
     // query string without any validation or sanitization. This allows attackers
     // to inject malicious SQL code by entering specially crafted input that
     // changes the query's intended logic.
     
     // Q2:
     // How could a user change the meaning of the SQL statement?
     // Example: A user could enter input like: 1 OR 1=1 -- which would change the
     // query to: SELECT * FROM products WHERE product_id = 1 OR 1=1 -- This
     // bypasses the condition entirely and returns all products instead of just
     // the requested one. They could also use UNION statements to extract data
     // from other tables.
      
     // Q3:
     // Why is trusting keyboard input a security risk?
     // Users and attackers can input any string they want, including
     // SQL keywords, operators, and comments. There's no automatic validation or
     // type checking of raw keyboard input. Attackers exploit this by crafting
     // input that breaks out of the intended SQL context to execute unintended
     // commands, potentially exposing sensitive data or modifying/deleting records.
     
     // Q4:
     // What is one secure way to fix this problem?
     // Use PreparedStatement instead of concatenating strings. This separates
     // the SQL structure from the data values. The ? placeholders are filled with
     // data through setInt, setString, etc, which ensures user input is
     // treated as data only, never as executable SQL code.

   
    
    // ============================================================================
    // PART 2: RECOGNIZING SAFER PRACTICE (4 pts)
    // ============================================================================
    
    /* 

                    two  code examples below.
    Code A
    String sql = "SELECT * FROM accounts WHERE email = '" + email + "'";
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(sql);

    Code B
    String sql = "SELECT * FROM accounts WHERE email = ?";
    PreparedStatement pstmt = conn.prepareStatement(sql);
    pstmt.setString(1, email);
    ResultSet rs = pstmt.executeQuery();

    */

    
    // Q1:
    // Which code example is safer?
    // Code B is safer. It uses PreparedStatement with parameterized
    // queries ?, while Code A directly links the email variable into
    // the SQL string, leaving it vulnerable to injection.
      
     // Q2:
     // Why is it safer?
     // PreparedStatement Code B separates SQL structure from data. The
     // database server knows that everything passed via setString is data, not
     // SQL code. This makes it impossible for special characters or SQL keywords
     // in the email to alter the query's structure or logic.
      
     // Q3:
     // Which code example is more likely to allow SQL injection?
     // Code A is more likely to allow SQL injection. String concatenation
     // mixes data with SQL syntax, so user input can break out and inject
     // malicious commands. For example, entering: admin'-- as the email would
     // bypass password checking by commenting out the rest of the query.
     
     // Q4:
     // Explain the main difference between the two examples.
     // Code A uses string concatenation Statement + user input, treating
     // the entire result as SQL code. Code B uses parameterized queries with
     // PreparedStatement, where SQL structure is defined first and user data is
     // added separately through setter methods. This architectural difference is
     // critical for security.
     
    
    
    
    // ============================================================================
    // Part 3: Secure Java Programming Task
    // ============================================================================

    public static void main(String[] args) {
        String url= "jdbc:ucanaccess://./data/TestDB.accdb";

        try (Connection conn = DriverManager.getConnection(url)) {
            System.out.println("Connected to database.");

            createTables(conn);

            insertCourse(conn, "Math", 3, "Fall");
            insertCourse(conn, "Calculus", 4, "Fall");

            insertStudent(conn, 1, "Alice", "CS", "alice@example.com");
            insertStudent(conn, 2, "Bob", "IT", "bob@example.com");

            updateCourse(conn, "Calculus", 5);

            selectCourse(conn, "Fall", 3);

            deleteStudent(conn, "Bob");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // -------------------------------------------------------------
    // Create Tables
    // -------------------------------------------------------------
    public static void createTables(Connection conn) throws SQLException {
        String studentSQL =
            "CREATE TABLE Student (" +
            "sid INTEGER, " +
            "sname TEXT(50), " +
            "major TEXT(30), " +
            "email TEXT(50))";

        String courseSQL =
            "CREATE TABLE Course (" +
            "cid TEXT(50), " +
            "credits INTEGER, " +
            "semester TEXT(20))";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(studentSQL);
            stmt.execute(courseSQL);
            System.out.println("Tables created.");
        } catch (SQLException e) {
            System.out.println("Tables may already exist. Continuing...");
        }
    }

    // -------------------------------------------------------------
    // insertCourse
    // -------------------------------------------------------------
    public static void insertCourse(Connection conn, String cid, int credits, String semester)
            throws SQLException {

        if (cid == null || cid.trim().isEmpty()) return;

        String sql = "INSERT INTO Course (cid, credits, semester) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cid);
            pstmt.setInt(2, credits);
            pstmt.setString(3, semester);
            pstmt.executeUpdate();
            System.out.println("Inserted course: " + cid);
        }
    }

    // -------------------------------------------------------------
    // insertStudent
    // -------------------------------------------------------------
    public static void insertStudent(Connection conn, int sid, String sname,
                                     String major, String email) throws SQLException {

        if (sname == null || sname.trim().isEmpty()) return;

        String sql = "INSERT INTO Student (sid, sname, major, email) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, sid);
            pstmt.setString(2, sname);
            pstmt.setString(3, major);
            pstmt.setString(4, email);
            pstmt.executeUpdate();
            System.out.println("Inserted student: " + sname);
        }
    }

    // -------------------------------------------------------------
    // updateCourse
    // -------------------------------------------------------------
    public static void updateCourse(Connection conn, String courseName, int newCredits)
            throws SQLException {

        String sql = "UPDATE Course SET credits = ? WHERE cid = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newCredits);
            pstmt.setString(2, courseName);
            pstmt.executeUpdate();
            System.out.println("Updated course: " + courseName);
        }
    }

    // -------------------------------------------------------------
    // selectCourse
    // -------------------------------------------------------------
    public static void selectCourse(Connection conn, String semester, int minCredits)
            throws SQLException {

        String sql = "SELECT * FROM Course WHERE semester = ? AND credits > ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, semester);
            pstmt.setInt(2, minCredits);

            ResultSet rs = pstmt.executeQuery();
            System.out.println("Courses in " + semester + " with credits > " + minCredits);

            while (rs.next()) {
                System.out.println(
                    rs.getString("cid") + " | " +
                    rs.getInt("credits") + " credits"
                );
            }
        }
    }

    // -------------------------------------------------------------
    // deleteStudent
    // -------------------------------------------------------------
    public static void deleteStudent(Connection conn, String name) throws SQLException {
        String sql = "DELETE FROM Student WHERE sname = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("Deleted student: " + name);
        }
    }
}


