package com.mthor.lifebooking.application.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record DoctorAvailabilityResponse(
        Long doctorId,
        LocalDate date,
        List<LocalDateTime> availableSlots
) {
}
