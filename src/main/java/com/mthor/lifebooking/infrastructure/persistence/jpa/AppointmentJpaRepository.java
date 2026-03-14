package com.mthor.lifebooking.infrastructure.persistence.jpa;

import com.mthor.lifebooking.domain.model.AppointmentStatus;
import com.mthor.lifebooking.infrastructure.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Long> {

    boolean existsByDoctorIdAndStartTime(Long doctorId, LocalDateTime startTime);

    boolean existsByDoctorIdAndStartTimeBetween(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end
    );

    List<AppointmentEntity> findByDoctorIdAndStartTimeBetween(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end
    );

    List<AppointmentEntity> findByDoctorIdAndStartTimeBetweenAndStatus(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end,
            AppointmentStatus status
    );

    List<AppointmentEntity> findByStatus(AppointmentStatus status);

}
