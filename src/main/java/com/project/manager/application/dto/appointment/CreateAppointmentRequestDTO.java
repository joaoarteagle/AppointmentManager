package com.project.manager.application.dto.appointment;
import com.project.manager.domain.enums.AppointmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


import java.time.LocalDateTime;

@Data
public class CreateAppointmentRequestDTO {
    @NotNull
    private Long userId;

    @NotNull
    private LocalDateTime dateTime;

}
