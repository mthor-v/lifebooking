package com.mthor.lifebooking.domain.repository;

import com.mthor.lifebooking.domain.model.Patient;

import java.util.Optional;

public interface PatientRepository {

    Patient save(Patient patient);

    Optional<Patient> findById(Long id);

    Optional<Patient> findByDocument(String document);

}
