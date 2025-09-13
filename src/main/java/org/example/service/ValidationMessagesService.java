package org.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.util.Properties;

public class ValidationMessagesService {

    private static final Logger LOG = LoggerFactory.getLogger(ValidationMessagesService.class);

    private static final Properties validationMessages;

    private static final String VALIDATION_MESSAGES_PROPERTIES = "ValidationMessages.properties";

    static {
        validationMessages = new Properties();
        try {
            validationMessages.load(new ClassPathResource(VALIDATION_MESSAGES_PROPERTIES).getInputStream());
        } catch (IOException e) {
            LOG.error("Error in loading validation messages", e);
        }
    }

    public static String getMessage(String key) {
        return validationMessages.getProperty(key);
    }
}