package com.mthor.lifebooking.application.service;

import com.mthor.lifebooking.application.dto.response.DoctorResponse;
import com.mthor.lifebooking.application.dto.request.RegisterDoctorRequest;

public interface DoctorService {

    DoctorResponse registerDoctor(RegisterDoctorRequest request);
}
