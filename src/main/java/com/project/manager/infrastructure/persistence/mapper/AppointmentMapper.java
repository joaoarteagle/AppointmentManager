package com.project.manager.infrastructure.persistence.mapper;
import com.project.manager.application.dto.appointment.AppointmentResponseDTO;
import com.project.manager.application.dto.appointment.CreateAppointmentRequestDTO;
import com.project.manager.domain.entities.Appointment;
import com.project.manager.infrastructure.persistence.entity.AppointmentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    Appointment toDomain(AppointmentEntity entity);

    AppointmentEntity toEntity(Appointment appointment);

    @Mapping(target = "id", ignore = true)
    Appointment toDomain(CreateAppointmentRequestDTO dto);

    AppointmentResponseDTO toResponseDTO(Appointment appointment);
}
