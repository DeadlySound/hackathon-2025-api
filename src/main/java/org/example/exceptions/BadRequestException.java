package org.example.exceptions;

public class BadRequestException extends CommonRuntimeException {

    public BadRequestException(Integer messageCode, Object... params) {
        super(messageCode, params);
    }
}
