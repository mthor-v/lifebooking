package com.mthor.lifebooking.application.service.impl;

import com.mthor.lifebooking.application.dto.response.DoctorResponse;
import com.mthor.lifebooking.application.dto.request.RegisterDoctorRequest;
import com.mthor.lifebooking.application.mapper.DoctorMapper;
import com.mthor.lifebooking.application.service.DoctorService;
import com.mthor.lifebooking.domain.exception.BusinessException;
import com.mthor.lifebooking.domain.model.Doctor;
import com.mthor.lifebooking.domain.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    @Override
    public DoctorResponse registerDoctor(RegisterDoctorRequest request) {

        doctorRepository.findByEmail(request.email())
                .ifPresent(d -> {
                    throw new BusinessException("Doctor already registered with this email");
                });

        Doctor doctor = DoctorMapper.toModel(request);

        Doctor saved = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(saved);
    }

}
