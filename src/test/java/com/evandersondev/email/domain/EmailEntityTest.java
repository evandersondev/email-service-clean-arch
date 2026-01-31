package com.evandersondev.email.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.evandersondev.email.domain.exception.InvalidBodyEmailException;
import com.evandersondev.email.domain.exception.InvalidEmailFormatException;
import com.evandersondev.email.domain.exception.InvalidSubjectEmailException;
import com.evandersondev.email.domain.valueobject.EmailAddress;

public class EmailEntityTest {

    @Test
    @DisplayName("Should create EmailEntity with correct values")
    void shouldCreateEmailEntityWithCorrectValues() {
        EmailEntity email = new EmailEntity(
                new EmailAddress("test@example.com"),
                "Subject",
                "Body");

        assertNotNull(email);
        assertEquals("test@example.com", email.getEmailTo().value());
        assertEquals("Subject", email.getSubject());
        assertEquals("Body", email.getBody());
    }

    @Test
    @DisplayName("Should throw InvalidEmailFormatException when email address is invalid")
    void shouldReturnInvalidEmailFormatExceptionWhenEmailAddressIsInvalid() {
        var ex = assertThrows(InvalidEmailFormatException.class, () -> {
            new EmailEntity(
                    new EmailAddress("invalid-email"),
                    "Subject",
                    "Body");
        });

        assertEquals("Invalid email format", ex.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = { "hi", "This is a long email subject that exceeds the 50 characters" })
    @DisplayName("Should throw InvalidSubjectEmailException when subject is invalid")
    void shouldReturnInvalidSubjectEmailExceptionWhenSubjectIsNotValid(String subject) {
        var ex = assertThrows(InvalidSubjectEmailException.class, () -> {
            new EmailEntity(
                    new EmailAddress("test@example.com"),
                    subject,
                    "Body");
        });

        assertEquals("Subject must be between 3 and 50 characters", ex.getMessage());
    }

    @Test
    @DisplayName("Should throw InvalidEmailFormatException when email address is empty or null")
    void shouldReturnInvalidBodyEmailExceptionWhenBodyIsEmptyOrNull() {
        var ex = assertThrows(InvalidBodyEmailException.class, () -> {
            new EmailEntity(
                    new EmailAddress("test@example.com"),
                    "Subject",
                    "");
        });

        assertEquals("Body cannot be empty", ex.getMessage());
    }

}
