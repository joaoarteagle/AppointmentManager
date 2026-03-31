package com.project.manager.application.dto.appointment;

import com.project.manager.domain.enums.AppointmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentResponseDTO {
    private Long id;
    private Long userId;
    private LocalDateTime dateTime;
    private String status;
}
