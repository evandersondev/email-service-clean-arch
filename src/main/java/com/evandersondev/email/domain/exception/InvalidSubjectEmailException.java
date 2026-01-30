package com.evandersondev.email.domain.exception;

public class InvalidSubjectEmailException extends DomainException {
    public InvalidSubjectEmailException(String message) {
        super(message);
    }
}
