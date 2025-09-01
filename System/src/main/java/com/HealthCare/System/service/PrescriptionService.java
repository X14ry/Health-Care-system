package com.HealthCare.System.service;

import com.HealthCare.System.dto.request.PrescriptionRequest;
import com.HealthCare.System.dto.response.PrescriptionResponse;
import java.util.List;

public interface PrescriptionService {
    PrescriptionResponse createPrescription(PrescriptionRequest request);
    List<PrescriptionResponse> getPrescriptionsByPatient(Long patientId);
    List<PrescriptionResponse> getPrescriptionsByDoctor(Long doctorId);
    List<PrescriptionResponse> getPendingPrescriptions();
}