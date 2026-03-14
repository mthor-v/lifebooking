package com.mthor.lifebooking.infrastructure.persistence.adapter;

import com.mthor.lifebooking.domain.model.Appointment;
import com.mthor.lifebooking.domain.model.AppointmentStatus;
import com.mthor.lifebooking.domain.repository.AppointmentRepository;
import com.mthor.lifebooking.infrastructure.persistence.entity.AppointmentEntity;
import com.mthor.lifebooking.infrastructure.persistence.jpa.AppointmentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AppointmentPersistenceAdapter implements AppointmentRepository {

    private final AppointmentJpaRepository appointmentJpaRepository;

    @Override
    public Appointment save(Appointment appointment) {

        AppointmentEntity entity = toEntity(appointment);

        AppointmentEntity saved = appointmentJpaRepository.save(entity);

        return toModel(saved);
    }

    @Override
    public Optional<Appointment> findById(Long id) {

        return appointmentJpaRepository
                .findById(id)
                .map(this::toModel);
    }

    @Override
    public boolean existsByDoctorAndTime(Long doctorId, LocalDateTime startTime) {

        return appointmentJpaRepository
                .existsByDoctorIdAndStartTime(doctorId, startTime);
    }

    @Override
    public List<Appointment> findAppointmentsByDoctorAndDate(Long doctorId, LocalDateTime start, LocalDateTime end) {

        return appointmentJpaRepository
                .findByDoctorIdAndStartTimeBetween(doctorId, start, end)
                .stream()
                .map(this::toModel)
                .toList();
    }

    @Override
    public boolean existsByDoctorIdAndStartTimeBetween(Long doctorId, LocalDateTime start, LocalDateTime end) {

        return appointmentJpaRepository
                .existsByDoctorIdAndStartTimeBetween(doctorId, start, end);
    }

    @Override
    public List<Appointment> findAppointmentsByDoctorAndDateAndStatus(Long doctorId, LocalDateTime start, LocalDateTime end, AppointmentStatus status) {

        return appointmentJpaRepository
                .findByDoctorIdAndStartTimeBetweenAndStatus(doctorId, start, end, status)
                .stream()
                .map(this::toModel)
                .toList();
    }

    @Override
    public List<Appointment> findByDoctorIdAndStartTimeBetween(Long doctorId, LocalDateTime start, LocalDateTime end) {

        return appointmentJpaRepository
                .findByDoctorIdAndStartTimeBetween(doctorId, start, end)
                .stream()
                .map(this::toModel)
                .toList();
    }

    @Override
    public List<Appointment> findByStatus(AppointmentStatus status) {

        return appointmentJpaRepository
                .findByStatus(status)
                .stream()
                .map(this::toModel)
                .toList();
    }

    private AppointmentEntity toEntity(Appointment appointment) {

        return AppointmentEntity.builder()
                .id(appointment.getId())
                .doctorId(appointment.getDoctorId())
                .patientId(appointment.getPatientId())
                .specialty(appointment.getSpecialty())
                .startTime(appointment.getStartTime())
                .endTime(appointment.getEndTime())
                .location(appointment.getLocation())
                .status(appointment.getStatus())
                .build();
    }

    private Appointment toModel(AppointmentEntity entity) {

        return Appointment.builder()
                .id(entity.getId())
                .doctorId(entity.getDoctorId())
                .patientId(entity.getPatientId())
                .specialty(entity.getSpecialty())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .location(entity.getLocation())
                .status(entity.getStatus())
                .build();
    }
}
