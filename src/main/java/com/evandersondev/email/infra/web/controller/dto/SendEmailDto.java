package com.evandersondev.email.infra.web.controller.dto;

import com.evandersondev.email.domain.EmailEntity;
import com.evandersondev.email.domain.valueobject.EmailAddress;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SendEmailDto(
        @NotBlank @Email String to,
        @Size(min = 3, max = 100) String subject,
        @Size(min = 3) String body) {

    public static EmailEntity toDomain(SendEmailDto dto) {
        return new EmailEntity(new EmailAddress(dto.to()), dto.subject(), dto.body());
    }
}
