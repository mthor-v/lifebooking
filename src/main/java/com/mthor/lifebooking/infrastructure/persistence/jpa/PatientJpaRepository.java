package com.mthor.lifebooking.infrastructure.persistence.jpa;

import com.mthor.lifebooking.infrastructure.persistence.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientJpaRepository extends JpaRepository<PatientEntity, Long> {

    Optional<PatientEntity> findByDocument(String document);

}
