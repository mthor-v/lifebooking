package com.mthor.lifebooking.application.service.impl;

import com.mthor.lifebooking.application.dto.response.DoctorAvailabilityResponse;
import com.mthor.lifebooking.application.service.AvailabilityService;
import com.mthor.lifebooking.domain.exception.BusinessException;
import com.mthor.lifebooking.domain.model.Appointment;
import com.mthor.lifebooking.domain.model.AppointmentStatus;
import com.mthor.lifebooking.domain.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class AvailabilityServiceImpl implements AvailabilityService {

    private static final int MORNING_START = 8;
    private static final int MORNING_END = 12;
    private static final int AFTERNOON_START = 13;
    private static final int AFTERNOON_END = 17;

    private final AppointmentRepository appointmentRepository;

    @Override
    public DoctorAvailabilityResponse getDoctorAvailability(Long doctorId, LocalDate date) {
        LocalDateTime startDay = date.atTime(8,0);
        LocalDateTime endDay = date.atTime(17,0);

        List<Appointment> appointments =
                appointmentRepository.findAppointmentsByDoctorAndDateAndStatus(
                        doctorId,
                        startDay,
                        endDay,
                        AppointmentStatus.SCHEDULED
                );

        Set<LocalDateTime> occupiedSlots = appointments.stream()
                .map(Appointment::getStartTime)
                .collect(Collectors.toSet());

        List<LocalDateTime> allSlots = generateSlots(date);

        List<LocalDateTime> availableSlots = allSlots.stream()
                .filter(slot -> !occupiedSlots.contains(slot))
                .toList();

        return new DoctorAvailabilityResponse(
                doctorId,
                date,
                availableSlots
        );
    }

    @Override
    public DoctorAvailabilityResponse getDoctorAvailability(Long doctorId, LocalDate date, LocalTime start, LocalTime end) {

        if (start != null && end != null && end.isBefore(start)) {
            throw new BusinessException("End time must be after start time");
        }

        List<LocalDateTime> allSlots = generateSlots(date);

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

        List<Appointment> appointments =
                appointmentRepository.findByDoctorIdAndStartTimeBetween(
                        doctorId,
                        startOfDay,
                        endOfDay
                );

        List<LocalDateTime> occupiedSlots = appointments.stream()
                .map(Appointment::getStartTime)
                .toList();

        List<LocalDateTime> availableSlots = allSlots.stream()
                .filter(slot -> !occupiedSlots.contains(slot))
                .toList();

        if (start != null && end != null) {
            availableSlots = availableSlots.stream()
                    .filter(slot -> {
                        LocalTime time = slot.toLocalTime();
                        return !time.isBefore(start) && time.isBefore(end);
                    })
                    .toList();
        }

        return new DoctorAvailabilityResponse(
                doctorId,
                date,
                availableSlots
        );
    }

    private List<LocalDateTime> generateSlots(LocalDate date) {

        List<LocalDateTime> morning =
                generateRange(date, MORNING_START, MORNING_END);

        List<LocalDateTime> afternoon =
                generateRange(date, AFTERNOON_START, AFTERNOON_END);

        return Stream.concat(morning.stream(), afternoon.stream())
                .toList();
    }

    private List<LocalDateTime> generateRange(LocalDate date, int startHour, int endHour) {

        LocalDateTime start = date.atTime(startHour, 0);
        LocalDateTime end = date.atTime(endHour, 0);

        return Stream.iterate(start, time -> time.isBefore(end), time -> time.plusMinutes(30))
                .toList();
    }

}
