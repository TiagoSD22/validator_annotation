package com.validator.core.validators;

import com.validator.annotations.Pattern;
import com.validator.core.FieldValidator;
import com.validator.core.ValidationException;

public class PatternValidator implements FieldValidator<Pattern> {
    
    @Override
    public void validate(Pattern annotation, Object value) {
        if (value == null) return;
        
        if (!value.toString().matches(annotation.value())) {
            throw new ValidationException(annotation.message());
        }
    }
}
