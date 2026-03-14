package com.mthor.lifebooking.application.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ScheduleAppointmentRequest(

        @NotNull(message = "Doctor id is required")
        Long doctorId,

        @NotNull(message = "Patient id is required")
        Long patientId,

        @NotBlank(message = "Specialty is required")
        String specialty,

        @NotNull(message = "Start time is required")
        @Future(message = "Appointment must be scheduled in the future")
        LocalDateTime startTime,

        @NotBlank(message = "Location is required")
        String location
) {
}
