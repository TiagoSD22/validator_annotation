package com.validator.core;

import java.lang.annotation.Annotation;

public interface FieldValidator<T extends Annotation> {
    void validate(T annotation, Object value);
}
