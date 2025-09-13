package org.example.exceptions;

import org.example.service.MessagesService;
import org.example.service.ValidationMessagesService;

import java.text.MessageFormat;

public abstract class CommonRuntimeException extends RuntimeException {

    protected CommonRuntimeException(Integer messageCode, Object... params) {
        super(MessageFormat.format(MessagesService.getMessage(messageCode), params));
    }

    protected CommonRuntimeException(String messageKey, Object... params) {
        super(MessageFormat.format(ValidationMessagesService.getMessage(messageKey), params));
    }

    public CommonRuntimeException() {
    }
}
