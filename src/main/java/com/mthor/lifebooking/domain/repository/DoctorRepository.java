package com.mthor.lifebooking.domain.repository;

import com.mthor.lifebooking.domain.model.Doctor;

import java.util.Optional;

public interface DoctorRepository {

    Doctor save(Doctor doctor);

    Optional<Doctor> findById(Long id);

    Optional<Doctor> findByEmail(String email);

}
