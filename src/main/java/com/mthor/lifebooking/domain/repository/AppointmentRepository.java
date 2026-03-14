package com.mthor.lifebooking.domain.repository;

import com.mthor.lifebooking.domain.model.Appointment;
import com.mthor.lifebooking.domain.model.AppointmentStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Appointment save(Appointment appointment);

    Optional<Appointment> findById(Long id);

    boolean existsByDoctorAndTime(Long doctorId, LocalDateTime startTime);

    List<Appointment> findAppointmentsByDoctorAndDate(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end
    );

    boolean existsByDoctorIdAndStartTimeBetween(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end
    );

    List<Appointment> findAppointmentsByDoctorAndDateAndStatus(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end,
            AppointmentStatus status
    );

    List<Appointment> findByDoctorIdAndStartTimeBetween(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end
    );

    List<Appointment> findByStatus(AppointmentStatus status);

}
