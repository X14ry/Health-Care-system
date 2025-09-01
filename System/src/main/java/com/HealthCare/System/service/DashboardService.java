package com.HealthCare.System.service;

import com.HealthCare.System.dto.response.DashboardStatsResponse;
import com.HealthCare.System.model.Appointment;
import com.HealthCare.System.model.User;
import com.HealthCare.System.model.enums.AppointmentStatus;
import com.HealthCare.System.model.enums.Role;
import com.HealthCare.System.repository.AppointmentRepository;
import com.HealthCare.System.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public DashboardStatsResponse getDashboardStats() {
        long totalPatients = userRepository.countByRole(Role.PATIENT);

        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime endOfDay = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);

        long todayAppointments = appointmentRepository.countByAppointmentDateBetween(startOfDay, endOfDay);
        long pendingPrescriptions = 0; // Would come from prescription service
        long urgentCases = appointmentRepository.countByStatus(AppointmentStatus.SCHEDULED);

        return DashboardStatsResponse.builder()
                .totalPatients(totalPatients)
                .todayAppointments(todayAppointments)
                .pendingPrescriptions(pendingPrescriptions)
                .urgentCases(urgentCases)
                .build();
    }

    public List<Appointment> getRecentAppointments() {
        return appointmentRepository.findTop5ByOrderByAppointmentDateDesc();
    }

    public List<User> getOnlineStaff() {
        return userRepository.findByRoleIn(Set.of(Role.DOCTOR, Role.STAFF));
    }
}