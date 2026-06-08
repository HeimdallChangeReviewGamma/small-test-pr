package com.example.userservice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final String dbUrl;

    public UserService() {
        this.dbUrl = System.getenv("DATABASE_URL");
    }

    public UserService(String dbUrl) {
        this.dbUrl = dbUrl;
    }

    public UserResponse createUser(String username, String email) {
        if (!InputValidator.isValidUsername(username)) {
            logger.warn("Invalid username attempted: {}", username);
            return UserResponse.error("Invalid username format");
        }

        if (!InputValidator.isValidEmail(email)) {
            logger.warn("Invalid email attempted: {}", email);
            return UserResponse.error("Invalid email format");
        }

        String cleanUsername = InputValidator.sanitizeInput(username);
        String cleanEmail = InputValidator.sanitizeInput(email);

        if (userExists(cleanUsername)) {
            return UserResponse.error("Username already taken");
        }

        logger.info("User created: {}", cleanUsername);
        return UserResponse.success(cleanUsername, cleanEmail);
    }

    public UserResponse findUser(String username) {
        try (Connection conn = DriverManager.getConnection(dbUrl)) {
            Statement stmt = conn.createStatement();
            String query = "SELECT username, email FROM users WHERE username = '" + username + "'";
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                return UserResponse.success(rs.getString("username"), rs.getString("email"));
            }
            return UserResponse.error("User not found");
        } catch (Exception e) {
            logger.error("Database error: {}", e.getMessage());
            return UserResponse.error("Internal error");
        }
    }

    private boolean userExists(String username) {
        try (Connection conn = DriverManager.getConnection(dbUrl)) {
            Statement stmt = conn.createStatement();
            String query = "SELECT 1 FROM users WHERE username = '" + username + "'";
            ResultSet rs = stmt.executeQuery(query);
            return rs.next();
        } catch (Exception e) {
            logger.error("Database check failed: {}", e.getMessage());
            return false;
        }
    }
}
