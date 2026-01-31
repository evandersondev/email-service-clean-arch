package com.evandersondev.email.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.evandersondev.email.application.exception.EmailDeliveryFailedException;
import com.evandersondev.email.domain.EmailEntity;
import com.evandersondev.email.domain.valueobject.EmailAddress;
import com.evandersondev.email.infra.mail.MailProvider;
import com.evandersondev.email.infra.mail.exception.MailProviderException;

@ExtendWith(MockitoExtension.class)
public class SendEmailUseCaseTest {

    @Mock
    private MailProvider mailProvider;

    @InjectMocks
    private SendEmailUseCase sendEmailUseCase;

    @Captor
    private ArgumentCaptor<EmailEntity> emailArgumentCaptor;

    @Test
    @DisplayName("Should send email with success")
    void shouldSendEmailWithSuccess() {
        var dummyEmail = new EmailEntity(
                new EmailAddress("test@example.com"),
                "Subject",
                "Body");

        doNothing().when(mailProvider).sendEmail(eq(dummyEmail));
        sendEmailUseCase.execute(dummyEmail);

        verify(mailProvider, times(1)).sendEmail(emailArgumentCaptor.capture());
        var capturedEmail = emailArgumentCaptor.getValue();
        assertEquals(dummyEmail.getEmailTo(), capturedEmail.getEmailTo());
    }

    @Test
    @DisplayName("Should throw EmailDeliveryFailedException when email delivery fails")
    void shouldThrowEmailDeliveryFailedExceptionWhenEmailDeliveryFails() throws MailProviderException {
        var dummyEmail = new EmailEntity(
                new EmailAddress("test@example.com"),
                "Subject",
                "Body");

        doThrow(MailProviderException.class).when(mailProvider).sendEmail(eq(dummyEmail));

        var ex = assertThrows(EmailDeliveryFailedException.class, () -> {
            sendEmailUseCase.execute(dummyEmail);
        });

        assertEquals("Email delivery failed", ex.getMessage());
    }
}
