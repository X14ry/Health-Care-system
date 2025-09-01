package com.HealthCare.System.repository;

import com.HealthCare.System.model.Appointment;
import com.HealthCare.System.model.enums.AppointmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.NonNullApi;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatientId(Long patientId);
    List<Appointment> findByDoctorId(Long doctorId);

    long countByAppointmentDateBetween(LocalDateTime start, LocalDateTime end);
    long countByStatus(AppointmentStatus status);

    @Query(value = "SELECT a FROM Appointment a",
            countQuery = "SELECT COUNT(a) FROM Appointment a")
    Page<Appointment> findAll(Pageable pageable);
    List<Appointment> findTop5ByOrderByAppointmentDateDesc();
}