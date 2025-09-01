package com.HealthCare.System.controller;

import com.HealthCare.System.dto.request.RegisterRequest;
import com.HealthCare.System.model.Doctor;
import com.HealthCare.System.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> createDoctor(
            @RequestBody RegisterRequest request) {
        // In practice, you would create the User first
        return ResponseEntity.ok(doctorService.createDoctorProfile(null, request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Doctor> getDoctorByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(doctorService.getDoctorByUserId(userId));
    }
}