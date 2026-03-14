package com.mthor.lifebooking.application.mapper;

import com.mthor.lifebooking.application.dto.response.AppointmentResponse;
import com.mthor.lifebooking.application.dto.request.ScheduleAppointmentRequest;
import com.mthor.lifebooking.domain.model.Appointment;
import com.mthor.lifebooking.domain.model.AppointmentStatus;

import java.time.LocalDateTime;

public class AppointmentMapper {

    private AppointmentMapper() {}

    public static Appointment toModel(
            ScheduleAppointmentRequest request,
            LocalDateTime endTime
    ) {

        return Appointment.builder()
                .doctorId(request.doctorId())
                .patientId(request.patientId())
                .specialty(request.specialty())
                .startTime(request.startTime())
                .endTime(endTime)
                .location(request.location())
                .status(AppointmentStatus.SCHEDULED)
                .build();
    }

    public static AppointmentResponse toResponse(Appointment appointment) {

        return new AppointmentResponse(
                appointment.getId(),
                appointment.getDoctorId(),
                appointment.getPatientId(),
                appointment.getSpecialty(),
                appointment.getStartTime(),
                appointment.getEndTime(),
                appointment.getLocation(),
                appointment.getStatus().name()
        );
    }

}
