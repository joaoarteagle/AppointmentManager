package com.project.manager.application.usecases.appointment;

import com.project.manager.application.dto.appointment.AppointmentResponseDTO;
import com.project.manager.domain.entities.Appointment;
import com.project.manager.domain.repositories.AppointmentRepository;
import com.project.manager.infrastructure.persistence.mapper.AppointmentMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class GetDailyAppointmentUsecase {

    private final AppointmentRepository repository;
    private final AppointmentMapper mapper;

    public GetDailyAppointmentUsecase(AppointmentRepository repository, AppointmentMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<AppointmentResponseDTO> execute(LocalDate date){
      LocalDateTime startOfDay = date.atStartOfDay();
      LocalDateTime endOfDay = date.atTime(23,59,59);
       return repository.findByDateTimeBetween(startOfDay, endOfDay)
               .stream()
               .sorted(Comparator.comparing(Appointment::getDateTime))
               .map(mapper::toResponseDTO)
               .toList();
    }

}
