package com.validator;

import com.validator.model.User;
import com.validator.core.ValidationException;

public class Main {
    public static void main(String[] args) {
        User user = new User();
        
        try {
            user.setEmail("user@example.com");
            user.setUsername("john_doe");
            user.setAge(25);
            user.setPhone("+1234567890");
            
            System.out.println("Valid user: " + user);
        } catch (ValidationException e) {
            System.err.println("Validation error: " + e.getMessage());
        }
        
        System.out.println("\n--- Testing validations ---\n");
        
        testValidation("Invalid email", () -> {
            User u = new User();
            u.setEmail("invalid-email");
        });
        
        testValidation("Null email", () -> {
            User u = new User();
            u.setEmail(null);
        });
        
        testValidation("Short username", () -> {
            User u = new User();
            u.setUsername("ab");
        });
        
        testValidation("Age over max", () -> {
            User u = new User();
            u.setAge(150);
        });
        
        testValidation("Invalid phone", () -> {
            User u = new User();
            u.setPhone("123");
        });
    }
    
    private static void testValidation(String testName, Runnable test) {
        try {
            test.run();
            System.out.println(testName + ": FAILED (no exception thrown)");
        } catch (ValidationException e) {
            System.out.println(testName + ": PASSED - " + e.getMessage());
        }
    }
}
