package com.project.manager.domain.repositories;

import com.project.manager.domain.entities.Appointment;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {
    Appointment save(Appointment appointment);
    Optional<Appointment> findByUserEmail(String email);
    Optional<Appointment> findByAppointmentId(Long id);
    List<Appointment> listAllAppointments();
}
