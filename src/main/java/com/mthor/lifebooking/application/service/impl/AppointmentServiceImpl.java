package com.mthor.lifebooking.application.service.impl;

import com.mthor.lifebooking.application.dto.request.RescheduleAppointmentRequest;
import com.mthor.lifebooking.application.dto.response.AppointmentResponse;
import com.mthor.lifebooking.application.dto.request.ScheduleAppointmentRequest;
import com.mthor.lifebooking.application.mapper.AppointmentMapper;
import com.mthor.lifebooking.application.service.AppointmentService;
import com.mthor.lifebooking.domain.exception.BusinessException;
import com.mthor.lifebooking.domain.model.Appointment;
import com.mthor.lifebooking.domain.model.AppointmentStatus;
import com.mthor.lifebooking.domain.model.Doctor;
import com.mthor.lifebooking.domain.repository.AppointmentRepository;
import com.mthor.lifebooking.domain.repository.DoctorRepository;
import com.mthor.lifebooking.domain.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Override
    public AppointmentResponse scheduleAppointment(ScheduleAppointmentRequest request) {

        validateAppointmentTime(request.startTime());

        Doctor doctor = doctorRepository
                .findById(request.doctorId())
                .orElseThrow(() -> new BusinessException("Doctor not found"));

        patientRepository
                .findById(request.patientId())
                .orElseThrow(() -> new BusinessException("Patient not found"));

        validateSpecialty(doctor, request.specialty());

        validateDoctorAvailability(request.doctorId(), request.startTime());

        LocalDateTime endTime = request.startTime().plusMinutes(30);

        Appointment appointment = AppointmentMapper.toModel(request, endTime);

        Appointment saved = appointmentRepository.save(appointment);

        return AppointmentMapper.toResponse(saved);
    }

    @Override
    public void rescheduleAppointment(Long appointmentId, RescheduleAppointmentRequest request) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new BusinessException("Only active appointments can be rescheduled");
        }

        LocalDateTime newStart = request.startTime();

        if (newStart.isBefore(LocalDateTime.now())) {
            throw new BusinessException("Cannot reschedule to a past time");
        }

        LocalDateTime newEnd = newStart.plusMinutes(30);

        boolean conflict = appointmentRepository.existsByDoctorIdAndStartTimeBetween(
                appointment.getDoctorId(),
                newStart,
                newEnd
        );

        if (conflict) {
            throw new BusinessException("Doctor already has an appointment at this time");
        }

        appointment.setStartTime(newStart);
        appointment.setEndTime(newEnd);

        if (request.location() != null) {
            appointment.setLocation(request.location());
        }

        appointmentRepository.save(appointment);
    }

    @Override
    public void cancelAppointment(Long appointmentId) {

        Appointment appointment = appointmentRepository
                .findById(appointmentId)
                .orElseThrow(() -> new BusinessException("Appointment not found"));

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new BusinessException("Only active appointments can be cancelled");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        appointmentRepository.save(appointment);
    }

    @Override
    public List<AppointmentResponse> getAppointmentsByDoctorAndDate(Long doctorId, LocalDate date) {

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

        List<Appointment> appointments =
                appointmentRepository.findByDoctorIdAndStartTimeBetween(
                        doctorId,
                        startOfDay,
                        endOfDay
                );

        return appointments.stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> getActiveAppointments() {

        List<Appointment> appointments =
                appointmentRepository.findByStatus(AppointmentStatus.SCHEDULED);

        return appointments.stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    private void validateAppointmentTime(LocalDateTime startTime) {

        if (startTime.isBefore(LocalDateTime.now())) {
            throw new BusinessException("Cannot schedule appointments in the past");
        }

        LocalTime time = startTime.toLocalTime();

        boolean validMorning =
                !time.isBefore(LocalTime.of(8, 0)) &&
                        time.isBefore(LocalTime.of(12, 0));

        boolean validAfternoon =
                !time.isBefore(LocalTime.of(13, 0)) &&
                        time.isBefore(LocalTime.of(17, 0));

        if (!(validMorning || validAfternoon)) {
            throw new BusinessException("Invalid appointment schedule");
        }
    }

    private void validateDoctorAvailability(Long doctorId, LocalDateTime startTime) {

        boolean exists = appointmentRepository
                .existsByDoctorAndTime(doctorId, startTime);

        if (exists) {
            throw new BusinessException("Doctor already has an appointment at this time");
        }
    }

    private void validateSpecialty(Doctor doctor, String requestedSpecialty) {

        if (!doctor.getSpecialty().equalsIgnoreCase(requestedSpecialty)) {
            throw new BusinessException("Doctor does not belong to requested specialty");
        }
    }

}
