package com.mthor.lifebooking.application.web.controller;

import com.mthor.lifebooking.application.dto.response.PatientResponse;
import com.mthor.lifebooking.application.dto.request.RegisterPatientRequest;
import com.mthor.lifebooking.application.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientResponse> registerPatient(
            @Valid @RequestBody RegisterPatientRequest request) {

        PatientResponse response = patientService.registerPatient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
