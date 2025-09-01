package com.HealthCare.System.dto.request;

import com.HealthCare.System.model.PrescriptionMedication;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionRequest {
    private Long patientId;
    private Long doctorId;
    private String medication;
    private String dosage;
    private String diagnosis;
    private String instructions;
    private List<PrescriptionMedication> medications;
}