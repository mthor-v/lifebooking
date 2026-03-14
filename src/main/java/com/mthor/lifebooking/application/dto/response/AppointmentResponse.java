package com.mthor.lifebooking.application.dto.response;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        Long doctorId,
        Long patientId,
        String specialty,
        LocalDateTime startTime,
        LocalDateTime endTime,
        String location,
        String status
) {
}
