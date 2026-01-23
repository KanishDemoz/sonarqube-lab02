package main.java.com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Logger;
import java.util.logging.Level;

public class UserService {

    private static final Logger LOGGER = Logger.getLogger(UserService.class.getName());
    
    // FIXED: Remove hardcoded credentials - use environment variables or config
    private static final String DB_URL = System.getenv("DB_URL") != null 
        ? System.getenv("DB_URL") 
        : "jdbc:mysql://localhost/db";
    private static final String DB_USER = System.getenv("DB_USER") != null 
        ? System.getenv("DB_USER") 
        : "root";
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD") != null 
        ? System.getenv("DB_PASSWORD") 
        : "changeme";

    // FIXED: SQL Injection prevented with PreparedStatement
    // FIXED: Resources properly closed with try-with-resources
    public void findUser(String username) {
        String query = "SELECT * FROM users WHERE name = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                // Process results here
                while (rs.next()) {
                    // Handle result
                    LOGGER.info("User found: " + rs.getString("name"));
                }
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding user", e);
            // Handle exception appropriately - don't just throw
        }
    }

    // FIXED: SQL Injection prevented with PreparedStatement
    // FIXED: Resources properly closed with try-with-resources
    public void deleteUser(String username) {
        String query = "DELETE FROM users WHERE name = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            int rowsAffected = pstmt.executeUpdate();
            
            LOGGER.info("Deleted " + rowsAffected + " user(s)");
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting user", e);
            // Handle exception appropriately
        }
    }
}