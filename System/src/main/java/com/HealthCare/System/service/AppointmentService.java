package com.HealthCare.System.service;

import com.HealthCare.System.dto.request.AppointmentRequest;
import com.HealthCare.System.dto.response.AppointmentResponse;
import java.util.List;

public interface AppointmentService {
    AppointmentResponse createAppointment(AppointmentRequest request);
    AppointmentResponse getAppointmentById(Long id);
    List<AppointmentResponse> getAllAppointments();
    List<AppointmentResponse> getAppointmentsByPatient(Long patientId);
    List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId);
    List<AppointmentResponse> getRecentAppointments(int limit);
    AppointmentResponse updateAppointment(Long id, AppointmentRequest request);
    void deleteAppointment(Long id);
}