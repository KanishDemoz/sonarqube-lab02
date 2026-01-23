package main.java.com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Custom unchecked exception to avoid "throws SQLException" pollution.
 * Wraps JDBC checked exceptions.
 */
public class DatabaseAccessException extends RuntimeException {

    public DatabaseAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class UserService {

    private static final String DB_URL_KEY  = "DB_URL";
    private static final String DB_USER_KEY = "DB_USER";
    private static final String DB_PASS_KEY = "DB_PASS";

    private static final String DEFAULT_DB_URL  = "jdbc:mysql://localhost/db";
    private static final String DEFAULT_DB_USER = "root";
    private static final String DEFAULT_DB_PASS = "admin123";   // ← fallback only – never use in prod!

    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;

    /**
     * Constructor reads credentials preferably from environment variables.
     * Falls back to defaults (for local/dev only).
     */
    public UserService() {
        this.dbUrl      = getEnvOrDefault(DB_URL_KEY,  DEFAULT_DB_URL);
        this.dbUser     = getEnvOrDefault(DB_USER_KEY, DEFAULT_DB_USER);
        this.dbPassword = getEnvOrDefault(DB_PASS_KEY, DEFAULT_DB_PASS);
    }

    private static String getEnvOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value != null && !value.trim().isEmpty()) ? value : defaultValue;
    }

    /**
     * Finds users matching the given username.
     *
     * @param username the username to search for (exact match)
     * @throws DatabaseAccessException if a database error occurs
     */
    public void findUser(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }

        String sql = "SELECT * FROM users WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                // In real code: process ResultSet → map to DTO/User objects
                // For demo we just consume it
                while (rs.next()) {
                    // e.g. String name = rs.getString("name");
                }
            }

        } catch (SQLException e) {
            throw new DatabaseAccessException("Failed to find user: " + username, e);
        }
    }

    /**
     * Deletes the user with the given username.
     *
     * @param username the username to delete (exact match)
     * @return number of rows affected (usually 0 or 1)
     * @throws DatabaseAccessException if a database error occurs
     */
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