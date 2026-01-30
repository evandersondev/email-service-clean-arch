package com.evandersondev.email.infra.mail.exception;

public class MailProviderException extends RuntimeException {
    public MailProviderException(String message, Throwable cause) {
        super(message, cause);
    }
}