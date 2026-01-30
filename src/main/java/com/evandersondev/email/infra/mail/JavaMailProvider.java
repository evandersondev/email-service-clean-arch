package com.evandersondev.email.infra.mail;

import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import com.evandersondev.email.domain.EmailEntity;
import com.evandersondev.email.infra.mail.exception.MailProviderException;

public class JavaMailProvider implements MailProvider {
    private final JavaMailSender mailSender;

    public JavaMailProvider(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendEmail(EmailEntity email) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email.getEmailTo().value());
        message.setSubject(email.getSubject());
        message.setText(email.getBody());

        try {
            mailSender.send(message);
        } catch (MailException e) {
            throw new MailProviderException("Mail provider error", e);
        }
    }
}
