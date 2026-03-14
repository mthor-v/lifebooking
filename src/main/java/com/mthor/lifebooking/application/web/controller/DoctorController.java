package com.mthor.lifebooking.application.web.controller;

import com.mthor.lifebooking.application.dto.response.DoctorAvailabilityResponse;
import com.mthor.lifebooking.application.dto.response.DoctorResponse;
import com.mthor.lifebooking.application.dto.request.RegisterDoctorRequest;
import com.mthor.lifebooking.application.service.AvailabilityService;
import com.mthor.lifebooking.application.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;
    private final AvailabilityService availabilityService;

    @PostMapping
    public ResponseEntity<DoctorResponse> registerDoctor(
            @Valid @RequestBody RegisterDoctorRequest request) {

        DoctorResponse response = doctorService.registerDoctor(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{doctorId}")
    public ResponseEntity<DoctorAvailabilityResponse> getDoctorAvailability(
            @PathVariable Long doctorId,
            @RequestParam LocalDate date) {

        DoctorAvailabilityResponse response =
                availabilityService.getDoctorAvailability(doctorId, date);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{doctorId}/availability")
    public ResponseEntity<DoctorAvailabilityResponse> getDoctorAvailability(
            @PathVariable Long doctorId,
            @RequestParam LocalDate date,
            @RequestParam(required = false) LocalTime start,
            @RequestParam(required = false) LocalTime end) {

        DoctorAvailabilityResponse response =
                availabilityService.getDoctorAvailability(doctorId, date, start, end);

        return ResponseEntity.ok(response);
    }

}
