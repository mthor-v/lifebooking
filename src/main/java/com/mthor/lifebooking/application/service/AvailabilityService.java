package com.mthor.lifebooking.application.service;

import com.mthor.lifebooking.application.dto.response.DoctorAvailabilityResponse;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AvailabilityService {

    DoctorAvailabilityResponse  getDoctorAvailability(Long id, LocalDate date);

    DoctorAvailabilityResponse getDoctorAvailability(
            Long doctorId,
            LocalDate date,
            LocalTime start,
            LocalTime end);

}
