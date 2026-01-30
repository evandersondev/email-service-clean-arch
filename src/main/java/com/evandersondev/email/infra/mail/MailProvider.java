package com.evandersondev.email.infra.mail;

import com.evandersondev.email.domain.EmailEntity;

public interface MailProvider {
    void sendEmail(EmailEntity email);
}
