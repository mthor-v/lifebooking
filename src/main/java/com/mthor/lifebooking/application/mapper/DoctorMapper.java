package com.mthor.lifebooking.application.mapper;

import com.mthor.lifebooking.application.dto.response.DoctorResponse;
import com.mthor.lifebooking.application.dto.request.RegisterDoctorRequest;
import com.mthor.lifebooking.domain.model.Doctor;

public class DoctorMapper {

    private DoctorMapper() {}

    public static Doctor toModel(RegisterDoctorRequest request) {
        return Doctor.builder()
                .name(request.name())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .specialty(request.specialty())
                .build();
    }

    public static DoctorResponse toResponse(Doctor doctor) {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getName(),
                doctor.getLastName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getSpecialty()
        );
    }

}
