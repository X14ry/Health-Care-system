package com.HealthCare.System.service;

import com.HealthCare.System.dto.response.PatientResponse;
import com.HealthCare.System.model.Patient;
import com.HealthCare.System.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientResponse getPatientByUserId(Long userId) {
        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapToResponse(patient);
    }

    private PatientResponse mapToResponse(Patient patient) {
        return PatientResponse.builder()
                .id(patient.getId())
                .userId(patient.getUser().getId())
                .medicalHistory(patient.getMedicalHistory())
                .insuranceInfo(patient.getInsuranceInfo()) // Fixed method name
                .build();
    }
}