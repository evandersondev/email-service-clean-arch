package com.evandersondev.email.domain.exception;

public class InvalidBodyEmailException extends DomainException {
    public InvalidBodyEmailException(String message) {
        super(message);
    }
}
