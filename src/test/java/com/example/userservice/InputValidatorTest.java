package com.example.userservice;

import org.junit.Test;
import static org.junit.Assert.*;

public class InputValidatorTest {

    @Test
    public void testValidUsername() {
        assertTrue(InputValidator.isValidUsername("john_doe"));
        assertTrue(InputValidator.isValidUsername("user-123"));
    }

    @Test
    public void testInvalidUsername() {
        assertFalse(InputValidator.isValidUsername(null));
        assertFalse(InputValidator.isValidUsername(""));
        assertFalse(InputValidator.isValidUsername("user@name"));
    }

    @Test
    public void testValidEmail() {
        assertTrue(InputValidator.isValidEmail("user@example.com"));
        assertTrue(InputValidator.isValidEmail("test.user+tag@domain.org"));
    }

    @Test
    public void testInvalidEmail() {
        assertFalse(InputValidator.isValidEmail(null));
        assertFalse(InputValidator.isValidEmail(""));
        assertFalse(InputValidator.isValidEmail("not-an-email"));
    }

    @Test
    public void testSanitizeInput() {
        assertEquals("hello world", InputValidator.sanitizeInput("  hello  world  "));
        assertEquals("", InputValidator.sanitizeInput(null));
    }
}
