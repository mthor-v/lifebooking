package com.mthor.lifebooking.application.service.impl;

import com.mthor.lifebooking.application.dto.response.PatientResponse;
import com.mthor.lifebooking.application.dto.request.RegisterPatientRequest;
import com.mthor.lifebooking.application.mapper.PatientMapper;
import com.mthor.lifebooking.application.service.PatientService;
import com.mthor.lifebooking.domain.exception.BusinessException;
import com.mthor.lifebooking.domain.model.Patient;
import com.mthor.lifebooking.domain.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public PatientResponse registerPatient(RegisterPatientRequest request) {

        patientRepository.findByDocument(request.document())
                .ifPresent(p -> {
                    throw new BusinessException("Patient already registered with this document");
                });

        Patient patient = PatientMapper.toModel(request);

        Patient saved = patientRepository.save(patient);

        return PatientMapper.toResponse(saved);

    }
}
