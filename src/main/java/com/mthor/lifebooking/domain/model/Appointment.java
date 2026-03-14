package com.mthor.lifebooking.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {

    private Long id;

    private Long doctorId;
    private Long patientId;

    private String specialty;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private String location;

    private AppointmentStatus status;

}
