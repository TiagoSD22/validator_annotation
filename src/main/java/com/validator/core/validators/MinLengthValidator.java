package com.validator.core.validators;

import com.validator.annotations.MinLength;
import com.validator.core.FieldValidator;
import com.validator.core.ValidationException;

public class MinLengthValidator implements FieldValidator<MinLength> {
    
    @Override
    public void validate(MinLength annotation, Object value) {
        if (value == null) return;
        
        if (value.toString().length() < annotation.value()) {
            throw new ValidationException(annotation.message());
        }
    }
}
