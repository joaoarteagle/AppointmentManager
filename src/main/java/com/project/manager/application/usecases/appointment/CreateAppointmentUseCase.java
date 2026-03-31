package com.project.manager.application.usecases.appointment;

import com.project.manager.application.dto.appointment.AppointmentResponseDTO;
import com.project.manager.application.dto.appointment.CreateAppointmentRequestDTO;
import com.project.manager.domain.entities.Appointment;
import com.project.manager.domain.enums.AppointmentStatus;
import com.project.manager.domain.repositories.AppointmentRepository;
import com.project.manager.infrastructure.persistence.mapper.AppointmentMapper;
import com.project.manager.presentation.exceptions.BusinessException;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class CreateAppointmentUseCase {

    private final AppointmentRepository repository;
    private final AppointmentMapper mapper;

    public CreateAppointmentUseCase(AppointmentRepository repository, AppointmentMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public AppointmentResponseDTO execute(CreateAppointmentRequestDTO dto){
        int hour = dto.getDateTime().getHour();
        LocalDateTime now = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));

        if(dto.getDateTime().isBefore(now)){
            throw new BusinessException("Não permitido agendar horarios anteriores do dia atual.");
        }
        if(hour < 8 || hour >= 18){
            throw new BusinessException("está fora do horario de agendamento");
        }
        if(repository.existsByDateTime(dto.getDateTime())){
            throw new BusinessException("Já existe um agendamento para este horário");
        }


        Appointment domain = mapper.toDomain(dto);

        domain.setStatus(AppointmentStatus.AGENDADO);

        Appointment saved = repository.save(domain);

        return mapper.toResponseDTO(saved);


    }

}
