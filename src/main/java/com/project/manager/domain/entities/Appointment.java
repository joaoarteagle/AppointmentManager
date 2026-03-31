package com.project.manager.domain.entities;
import com.project.manager.domain.enums.AppointmentStatus;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Appointment {
    private Long id;
    private Long userId;
    private LocalDateTime dateTime;
    private AppointmentStatus status;


    public void cancel(){
        if(this.status == AppointmentStatus.CANCELADO){
            throw new IllegalStateException("Appointment already canceled");
        }

        this.status = AppointmentStatus.CANCELADO;
    }

    public void complete(){
        if(this.status != AppointmentStatus.AGENDADO){
            throw new IllegalStateException("Only scheduled appointment can be completed");
        }
        this.status = AppointmentStatus.CONCLUIDO;
    }
}
