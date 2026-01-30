package com.evandersondev.email.domain;

import com.evandersondev.email.domain.exception.InvalidBodyEmailException;
import com.evandersondev.email.domain.exception.InvalidSubjectEmailException;
import com.evandersondev.email.domain.valueobject.EmailAddress;

import lombok.Getter;

@Getter
public class EmailEntity {

    private EmailAddress emailTo;
    private String subject;
    private String body;

    public EmailEntity(EmailAddress emailTo, String subject, String body) {
        if (subject.length() < 3 || subject.length() > 100) {
            throw new InvalidSubjectEmailException("Subject must be between 3 and 100 characters");
        }

        if (body == null || body.isEmpty()) {
            throw new InvalidBodyEmailException("Body cannot be empty");
        }

        this.emailTo = emailTo;
        this.subject = subject;
        this.body = body;
    }

}
