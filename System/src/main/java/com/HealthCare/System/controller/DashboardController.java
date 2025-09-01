package com.HealthCare.System.controller;

import com.HealthCare.System.dto.response.DashboardStatsResponse;
import com.HealthCare.System.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsResponse> getDashboardStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    @GetMapping("/recent-appointments")
    public ResponseEntity<?> getRecentAppointments() {
        return ResponseEntity.ok(dashboardService.getRecentAppointments());
    }

    @GetMapping("/online-staff")
    public ResponseEntity<?> getOnlineStaff() {
        return ResponseEntity.ok(dashboardService.getOnlineStaff());
    }
}