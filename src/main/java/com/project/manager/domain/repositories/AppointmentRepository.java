package com.project.manager.domain.repositories;

import com.project.manager.domain.entities.Appointment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {
    Appointment save(Appointment appointment);
    List<Appointment> findByUserId(Long userId);
    Optional<Appointment> findById(Long id);
    List<Appointment> findAll();
    Boolean existsByDateTime(LocalDateTime dateTime);
    List<Appointment> findByDateTimeBetween(LocalDateTime start, LocalDateTime end);
}
