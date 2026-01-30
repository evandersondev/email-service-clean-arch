package com.evandersondev.email.infra.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.evandersondev.email.application.exception.EmailDeliveryFailedException;
import com.evandersondev.email.domain.exception.DomainException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailDeliveryFailedException.class)
    public ProblemDetail handleInvalidEmail(EmailDeliveryFailedException ex) {
        var pd = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        pd.setTitle("Delivery Failed");
        pd.setDetail(ex.getMessage());
        return pd;
    }

    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleEmailDeliveryFailed(DomainException ex) {
        var pd = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_CONTENT);
        pd.setTitle("Domain Validation Error");
        pd.setDetail(ex.getMessage());
        return pd;
    }

}
