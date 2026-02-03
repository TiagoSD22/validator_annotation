package com.validator.model;

import com.validator.annotations.*;
import com.validator.core.Validator;

public class User {
    
    @NotNull(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @NotNull
    @MinLength(value = 3, message = "Username must be at least 3 characters")
    private String username;
    
    @Max(value = 120, message = "Age cannot exceed 120")
    private Integer age;
    
    @Pattern(value = "^\\+?[0-9]{10,15}$", message = "Invalid phone number")
    private String phone;
    
    public void setEmail(String email) {
        Validator.validate(this, "email", email);
        this.email = email;
    }
    
    public void setUsername(String username) {
        Validator.validate(this, "username", username);
        this.username = username;
    }
    
    public void setAge(Integer age) {
        Validator.validate(this, "age", age);
        this.age = age;
    }
    
    public void setPhone(String phone) {
        Validator.validate(this, "phone", phone);
        this.phone = phone;
    }
    
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public Integer getAge() { return age; }
    public String getPhone() { return phone; }
    
    @Override
    public String toString() {
        return "User{email='%s', username='%s', age=%d, phone='%s'}".formatted(email, username, age, phone);
    }
}
