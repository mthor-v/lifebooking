package com.mthor.lifebooking.application.web.controller;

import com.mthor.lifebooking.application.dto.request.RescheduleAppointmentRequest;
import com.mthor.lifebooking.application.dto.response.AppointmentResponse;
import com.mthor.lifebooking.application.dto.request.ScheduleAppointmentRequest;
import com.mthor.lifebooking.application.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> getAppointmentsByDoctorAndDate(
            @RequestParam Long doctorId,
            @RequestParam LocalDate date) {

        List<AppointmentResponse> response =
                appointmentService.getAppointmentsByDoctorAndDate(doctorId, date);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    public ResponseEntity<List<AppointmentResponse>> getActiveAppointments() {

        List<AppointmentResponse> response =
                appointmentService.getActiveAppointments();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<AppointmentResponse> scheduleAppointment(
            @Valid @RequestBody ScheduleAppointmentRequest request) {

        AppointmentResponse response =
                appointmentService.scheduleAppointment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{appointmentId}/reschedule")
    public ResponseEntity<Void> rescheduleAppointment(
            @PathVariable Long appointmentId,
            @Valid @RequestBody RescheduleAppointmentRequest request) {

        appointmentService.rescheduleAppointment(appointmentId, request);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id) {

        appointmentService.cancelAppointment(id);

        return ResponseEntity.noContent().build();
    }

}
