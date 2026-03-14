package com.mthor.lifebooking.application.dto.response;

public record DoctorResponse(
        Long id,
        String name,
        String lastName,
        String email,
        String phone,
        String specialty
) {
}
