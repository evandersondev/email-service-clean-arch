package com.evandersondev.email.domain.exception;

public class InvalidEmailFormatException extends DomainException {
    public InvalidEmailFormatException(String message) {
        super(message);
    }
}
