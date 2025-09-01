package com.HealthCare.System.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StaffResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String profileImage;
    private String position;
    private String department;
    private String qualifications;
    private Boolean isOnline;
}