package com.example.userservice;

public class UserResponse {
    private final boolean success;
    private final String message;
    private final String username;
    private final String email;

    private UserResponse(boolean success, String message, String username, String email) {
        this.success = success;
        this.message = message;
        this.username = username;
        this.email = email;
    }

    public static UserResponse success(String username, String email) {
        return new UserResponse(true, "User created successfully", username, email);
    }

    public static UserResponse error(String message) {
        return new UserResponse(false, message, null, null);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}
