package com.mthor.lifebooking.infrastructure.persistence.adapter;

import com.mthor.lifebooking.domain.model.Patient;
import com.mthor.lifebooking.domain.repository.PatientRepository;
import com.mthor.lifebooking.infrastructure.persistence.entity.PatientEntity;
import com.mthor.lifebooking.infrastructure.persistence.jpa.PatientJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PatientPersistenceAdapter implements PatientRepository {

    private final PatientJpaRepository patientJpaRepository;

    @Override
    public Patient save(Patient patient) {

        PatientEntity entity = toEntity(patient);

        PatientEntity saved = patientJpaRepository.save(entity);

        return toModel(saved);
    }

    @Override
    public Optional<Patient> findById(Long id) {

        return patientJpaRepository
                .findById(id)
                .map(this::toModel);
    }

    @Override
    public Optional<Patient> findByDocument(String document) {

        return patientJpaRepository
                .findByDocument(document)
                .map(this::toModel);
    }

    private PatientEntity toEntity(Patient patient) {

        return PatientEntity.builder()
                .id(patient.getId())
                .name(patient.getName())
                .lastName(patient.getLastName())
                .document(patient.getDocument())
                .email(patient.getEmail())
                .phone(patient.getPhone())
                .build();
    }

    private Patient toModel(PatientEntity entity) {

        return Patient.builder()
                .id(entity.getId())
                .name(entity.getName())
                .lastName(entity.getLastName())
                .document(entity.getDocument())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .build();
    }
}
