package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Service for user-related database operations.
 */
public class UserService {

    private static final String DB_URL_KEY  = "DB_URL";
    private static final String DB_USER_KEY = "DB_USER";
    private static final String DB_PASS_KEY = "DB_PASS";

    private static final String DEFAULT_DB_URL  = "jdbc:mysql://localhost/db";
    private static final String DEFAULT_DB_USER = "root";
    private static final String DEFAULT_DB_PASS = "admin123";  // fallback – never use in prod!

    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;

    public UserService() {
        this.dbUrl      = getEnvOrDefault(DB_URL_KEY,  DEFAULT_DB_URL);
        this.dbUser     = getEnvOrDefault(DB_USER_KEY, DEFAULT_DB_USER);
        this.dbPassword = getEnvOrDefault(DB_PASS_KEY, DEFAULT_DB_PASS);
    }

    private static String getEnvOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value != null && !value.trim().isEmpty()) ? value : defaultValue;
    }

    public void findUser(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }

        String sql = "SELECT id, name, email FROM users WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                // In real app: map to objects / return list
                while (rs.next()) {
                    // process result
                }
            }

        } catch (SQLException e) {
            throw new DatabaseAccessException("Failed to find user: " + username, e);
        }
    }

    public int deleteUser(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }

        String sql = "DELETE FROM users WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            return ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseAccessException("Failed to delete user: " + username, e);
        }
    }
}