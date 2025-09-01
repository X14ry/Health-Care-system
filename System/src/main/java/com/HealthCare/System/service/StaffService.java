package com.HealthCare.System.service;

import com.HealthCare.System.dto.request.StaffRequest;
import com.HealthCare.System.dto.response.StaffResponse;
import com.HealthCare.System.model.Staff;
import com.HealthCare.System.model.User;
import com.HealthCare.System.model.enums.Role;
import com.HealthCare.System.repository.StaffRepository;
import com.HealthCare.System.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StaffService {
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public StaffResponse createStaff(StaffRequest request) {
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.STAFF)
                .profileImage(request.getProfileImage())
                .build();
        
        User savedUser = userRepository.save(user);

        Staff staff = Staff.builder()
                .user(savedUser)
                .position(request.getPosition())
                .department(request.getDepartment())
                .qualifications(request.getQualifications())
                .build();

        Staff savedStaff = staffRepository.save(staff);
        return mapToResponse(savedStaff);
    }

    public List<StaffResponse> getAllStaff() {
        return staffRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public StaffResponse getStaffById(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found"));
        return mapToResponse(staff);
    }

    private StaffResponse mapToResponse(Staff staff) {
        return StaffResponse.builder()
                .id(staff.getId())
                .firstName(staff.getUser().getFirstName())
                .lastName(staff.getUser().getLastName())
                .email(staff.getUser().getEmail())
                .profileImage(staff.getUser().getProfileImage())
                .position(staff.getPosition())
                .department(staff.getDepartment())
                .qualifications(staff.getQualifications())
                .isOnline(staff.getUser().isOnline())
                .build();
    }
}