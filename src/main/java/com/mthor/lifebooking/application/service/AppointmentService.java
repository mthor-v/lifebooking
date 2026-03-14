package com.mthor.lifebooking.application.service;

import com.mthor.lifebooking.application.dto.request.RescheduleAppointmentRequest;
import com.mthor.lifebooking.application.dto.response.AppointmentResponse;
import com.mthor.lifebooking.application.dto.request.ScheduleAppointmentRequest;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {

    AppointmentResponse scheduleAppointment(ScheduleAppointmentRequest request);

    void rescheduleAppointment(Long appointmentId, RescheduleAppointmentRequest request);

    void cancelAppointment(Long id);

    List<AppointmentResponse> getAppointmentsByDoctorAndDate(Long doctorId, LocalDate date);

    List<AppointmentResponse> getActiveAppointments();

}
