package com.validator.core.validators;

import com.validator.annotations.Email;
import com.validator.core.FieldValidator;
import com.validator.core.ValidationException;

public class EmailValidator implements FieldValidator<Email> {
    
    @Override
    public void validate(Email annotation, Object value) {
        if (value == null) return;
        
        String email = value.toString();
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ValidationException(annotation.message());
        }
    }
}
