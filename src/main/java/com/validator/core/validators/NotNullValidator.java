package com.validator.core.validators;

import com.validator.annotations.NotNull;
import com.validator.core.FieldValidator;
import com.validator.core.ValidationException;

public class NotNullValidator implements FieldValidator<NotNull> {
    
    @Override
    public void validate(NotNull annotation, Object value) {
        if (value == null) {
            throw new ValidationException(annotation.message());
        }
    }
}
