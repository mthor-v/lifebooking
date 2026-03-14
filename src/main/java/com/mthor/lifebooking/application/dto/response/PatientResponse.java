package com.mthor.lifebooking.application.dto.response;

public record PatientResponse(
        Long id,
        String name,
        String lastName,
        String document,
        String email,
        String phone
) {
}
