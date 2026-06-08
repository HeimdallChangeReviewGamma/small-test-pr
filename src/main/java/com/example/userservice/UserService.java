package com.example.userservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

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

        logger.info("User created: {}", cleanUsername);
        return UserResponse.success(cleanUsername, cleanEmail);
    }
}
