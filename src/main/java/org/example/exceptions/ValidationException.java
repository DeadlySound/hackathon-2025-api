package org.example.exceptions;

import javax.validation.ConstraintViolation;
import java.util.Set;

public class ValidationException extends CommonRuntimeException {

    private Set<ConstraintViolation<Object>> violations;

    public ValidationException() {
    }

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(Set<ConstraintViolation<Object>> violations) {
        this.violations = violations;
    }

    public String getViolationMessages() {
        StringBuilder builder = new StringBuilder();
        for (ConstraintViolation<Object> violation : violations) {
            builder.append(violation.getMessage()).append(" ");
        }
        return builder.toString();
    }
}