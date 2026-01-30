package com.evandersondev.email.application.usecase;

import org.springframework.stereotype.Service;

import com.evandersondev.email.application.exception.EmailDeliveryFailedException;
import com.evandersondev.email.domain.EmailEntity;
import com.evandersondev.email.infra.mail.MailProvider;
import com.evandersondev.email.infra.mail.exception.MailProviderException;

@Service
public class SendEmailUseCase {

    private final MailProvider mailProvider;

    public SendEmailUseCase(MailProvider mailProvider) {
        this.mailProvider = mailProvider;
    }

    public void execute(EmailEntity email) {
        try {
            mailProvider.sendEmail(email);
        } catch (MailProviderException e) {
            throw new EmailDeliveryFailedException(
                    "Email delivery failed",
                    e);
        }
    }

}
