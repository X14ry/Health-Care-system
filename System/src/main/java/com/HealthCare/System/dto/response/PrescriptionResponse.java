package com.HealthCare.System.dto.response;

import com.HealthCare.System.model.PrescriptionMedication;
import com.HealthCare.System.model.enums.PrescriptionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionResponse {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private String medication;
    private String dosage;
    private String diagnosis;
    private String instructions;
    private List<PrescriptionMedication> medications;
    private PrescriptionStatus prescriptionStatus;
    private LocalDateTime createdAt;
}