package com.HealthCare.System.dto.request;

import com.HealthCare.System.model.enums.Role;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String email;

    @NotBlank
    private String password;

    private Role role;
    private String profileImage;

    // Doctor specific fields
    private String specialization;
    private String licenseNumber;
    private String department;
    private String biography;

    // Staff specific fields
    private String position;
    private String qualifications;
}