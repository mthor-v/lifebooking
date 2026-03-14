package com.mthor.lifebooking.application.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RescheduleAppointmentRequest(

        @NotNull(message = "Start time is required")
        @Future(message = "Appointment must be scheduled in the future")
        LocalDateTime startTime,

        String location
) {}
