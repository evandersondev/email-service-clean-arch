package com.evandersondev.email.domain.valueobject;

import com.evandersondev.email.domain.exception.InvalidEmailFormatException;

public class EmailAddress {

    private final String value;

    public EmailAddress(String value) {
        if (value == null || value.isBlank() || !value.contains("@")) {
            throw new InvalidEmailFormatException("Invalid email format");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }
}
