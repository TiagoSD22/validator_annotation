package com.validator.core;

import com.validator.annotations.*;
import com.validator.core.validators.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class Validator {
    
    private static final Map<Class<? extends Annotation>, FieldValidator<?>> validators = new HashMap<>();
    
    static {
        validators.put(NotNull.class, new NotNullValidator());
        validators.put(Email.class, new EmailValidator());
        validators.put(MinLength.class, new MinLengthValidator());
        validators.put(Max.class, new MaxValidator());
        validators.put(Pattern.class, new PatternValidator());
    }
    
    public static void validate(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            
            for (Annotation annotation : field.getAnnotations()) {
                FieldValidator validator = validators.get(annotation.annotationType());
                if (validator != null) {
                    validator.validate(annotation, value);
                }
            }
            
        } catch (NoSuchFieldException e) {
            throw new RuntimeException("Field not found: " + fieldName);
        }
    }
    
    public static void registerValidator(Class<? extends Annotation> annotationType, FieldValidator<?> validator) {
        validators.put(annotationType, validator);
    }
}
