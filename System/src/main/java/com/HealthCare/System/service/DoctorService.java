package com.HealthCare.System.service;

import com.HealthCare.System.dto.request.RegisterRequest;
import com.HealthCare.System.model.Doctor;
import com.HealthCare.System.model.User;
import com.HealthCare.System.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public Doctor createDoctorProfile(User user, RegisterRequest request) {
        Doctor doctor = Doctor.builder()
                .user(user)
                .specialization(request.getSpecialization())
                .licenseNumber(request.getLicenseNumber())
                .department(request.getDepartment())
                .biography(request.getBiography())
                .build();
        return doctorRepository.save(doctor);
    }

    public Doctor getDoctorByUserId(Long userId) {
        return doctorRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }
}