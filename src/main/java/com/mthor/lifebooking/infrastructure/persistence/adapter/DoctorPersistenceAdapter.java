package com.mthor.lifebooking.infrastructure.persistence.adapter;

import com.mthor.lifebooking.domain.model.Doctor;
import com.mthor.lifebooking.domain.repository.DoctorRepository;
import com.mthor.lifebooking.infrastructure.persistence.entity.DoctorEntity;
import com.mthor.lifebooking.infrastructure.persistence.jpa.DoctorJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DoctorPersistenceAdapter implements DoctorRepository {

    private final DoctorJpaRepository doctorJpaRepository;

    @Override
    public Doctor save(Doctor doctor) {

        DoctorEntity entity = toEntity(doctor);

        DoctorEntity saved = doctorJpaRepository.save(entity);

        return toModel(saved);
    }

    @Override
    public Optional<Doctor> findById(Long id) {

        return doctorJpaRepository
                .findById(id)
                .map(this::toModel);
    }

    @Override
    public Optional<Doctor> findByEmail(String email) {

        return doctorJpaRepository
                .findByEmail(email)
                .map(this::toModel);
    }

    private DoctorEntity toEntity(Doctor doctor) {

        return DoctorEntity.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .lastName(doctor.getLastName())
                .email(doctor.getEmail())
                .phone(doctor.getPhone())
                .specialty(doctor.getSpecialty())
                .build();
    }

    private Doctor toModel(DoctorEntity entity) {

        return Doctor.builder()
                .id(entity.getId())
                .name(entity.getName())
                .lastName(entity.getLastName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .specialty(entity.getSpecialty())
                .build();
    }
}
