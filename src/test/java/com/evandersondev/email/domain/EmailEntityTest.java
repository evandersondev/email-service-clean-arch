package com.evandersondev.email.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.evandersondev.email.domain.exception.InvalidEmailFormatException;
import com.evandersondev.email.domain.exception.InvalidSubjectEmailException;
import com.evandersondev.email.domain.valueobject.EmailAddress;

public class EmailEntityTest {

    @Test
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
    void shouldReturnInvalidEmailFormatExceptionWhenEmailAddressIsInvalid() {
        assertThrows(InvalidEmailFormatException.class, () -> {
            new EmailEntity(
                    new EmailAddress("invalid-email"),
                    "Subject",
                    "Body");
        });
    }

    @Test
    void shouldReturnInvalidSubjectEmailExceptionWhenSubjectIsNotValid() {
        assertThrows(InvalidSubjectEmailException.class, () -> {
            new EmailEntity(
                    new EmailAddress("test@example.com"),
                    "Subject",
                    "Body");
        });
    }

}
