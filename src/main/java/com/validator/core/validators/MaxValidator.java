package com.validator.core.validators;

import com.validator.annotations.Max;
import com.validator.core.FieldValidator;
import com.validator.core.ValidationException;

public class MaxValidator implements FieldValidator<Max> {
    
    @Override
    public void validate(Max annotation, Object value) {
        if (value == null) return;
        
        if (value instanceof Number num && num.intValue() > annotation.value()) {
            throw new ValidationException(annotation.message());
        }
    }
}
