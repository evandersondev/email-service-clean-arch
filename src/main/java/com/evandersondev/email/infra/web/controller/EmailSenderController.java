package com.evandersondev.email.infra.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evandersondev.email.application.usecase.SendEmailUseCase;
import com.evandersondev.email.infra.web.controller.dto.SendEmailDto;

@RestController
@RequestMapping("/api/email")
public class EmailSenderController {

    private final SendEmailUseCase sendEmailUseCase;

    public EmailSenderController(SendEmailUseCase sendEmailUseCase) {
        this.sendEmailUseCase = sendEmailUseCase;
    }

    @PostMapping
    public ResponseEntity<String> sendEmail(@RequestBody SendEmailDto dto) {
        sendEmailUseCase.execute(SendEmailDto.toDomain(dto));
        return ResponseEntity.ok("Email sent successfully");
    }
}
