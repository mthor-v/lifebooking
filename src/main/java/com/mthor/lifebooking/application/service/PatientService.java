package com.mthor.lifebooking.application.service;

import com.mthor.lifebooking.application.dto.response.PatientResponse;
import com.mthor.lifebooking.application.dto.request.RegisterPatientRequest;

public interface PatientService {

    PatientResponse registerPatient(RegisterPatientRequest request);

}
