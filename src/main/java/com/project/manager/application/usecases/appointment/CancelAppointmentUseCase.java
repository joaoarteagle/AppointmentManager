package com.project.manager.application.usecases.appointment;
import com.project.manager.application.dto.appointment.AppointmentResponseDTO;
import com.project.manager.domain.entities.Appointment;
import com.project.manager.domain.repositories.AppointmentRepository;
import com.project.manager.infrastructure.persistence.mapper.AppointmentMapper;
import com.project.manager.presentation.exceptions.NotFoundException;

public class CancelAppointmentUseCase {
    private final AppointmentRepository repository;
    private final AppointmentMapper mapper;

    public CancelAppointmentUseCase(AppointmentRepository repository, AppointmentMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public AppointmentResponseDTO execute(Long id){
        Appointment appointment = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment with id " + id + " not found"));
        appointment.cancel();
        Appointment updated = repository.save(appointment);
        return mapper.toResponseDTO(updated);
    }

}
