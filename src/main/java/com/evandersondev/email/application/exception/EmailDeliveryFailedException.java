package com.evandersondev.email.application.exception;

public class EmailDeliveryFailedException extends RuntimeException {
    public EmailDeliveryFailedException(String message, Throwable cause) {
        super(message, cause);
    }
}
