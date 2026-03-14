package com.mthor.lifebooking.application.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterPatientRequest(

        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "Document is required")
        String document,

        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email,

        String phone
) {
}
