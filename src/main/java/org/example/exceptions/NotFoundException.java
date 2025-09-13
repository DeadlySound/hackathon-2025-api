package org.example.exceptions;

public class NotFoundException extends CommonRuntimeException {

    public NotFoundException(Integer messageCode, Object... params) {
        super(messageCode, params);
    }
}
