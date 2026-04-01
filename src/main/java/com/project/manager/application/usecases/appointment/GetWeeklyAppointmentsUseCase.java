package com.project.manager.application.usecases.appointment;
import com.project.manager.application.dto.appointment.AppointmentResponseDTO;
import com.project.manager.domain.entities.Appointment;
import com.project.manager.domain.repositories.AppointmentRepository;
import com.project.manager.infrastructure.persistence.mapper.AppointmentMapper;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class GetWeeklyAppointmentsUseCase {

    private final AppointmentRepository repository;
    private final AppointmentMapper mapper;

    public GetWeeklyAppointmentsUseCase(AppointmentRepository repository, AppointmentMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<AppointmentResponseDTO> execute(LocalDate date){
        LocalDate startOfWeek = date.with(DayOfWeek.MONDAY);
        LocalDate endOfWeek  = startOfWeek.plusDays(6);

        LocalDateTime start = startOfWeek.atStartOfDay();
        LocalDateTime end = endOfWeek.atTime(23,59,59);

        return repository.findByDateTimeBetween(start, end)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();

    }

}
