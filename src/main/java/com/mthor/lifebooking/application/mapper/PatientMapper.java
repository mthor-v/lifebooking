package com.mthor.lifebooking.application.mapper;

import com.mthor.lifebooking.application.dto.response.PatientResponse;
import com.mthor.lifebooking.application.dto.request.RegisterPatientRequest;
import com.mthor.lifebooking.domain.model.Patient;

public class PatientMapper {

    private PatientMapper() {}

    public static Patient toModel(RegisterPatientRequest request) {
        return Patient.builder()
                .name(request.name())
                .lastName(request.lastName())
                .document(request.document())
                .email(request.email())
                .phone(request.phone())
                .build();
    }

    public static PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getName(),
                patient.getLastName(),
                patient.getDocument(),
                patient.getEmail(),
                patient.getPhone()
        );
    }

}
