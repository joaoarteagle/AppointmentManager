package com.project.manager.domain.entities;
import com.project.manager.domain.enums.AppointmentStatus;
import com.project.manager.presentation.exceptions.DomainException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    private Long id;
    private Long userId;
    private LocalDateTime dateTime;
    private AppointmentStatus status;


    public void cancel(){

        if(this.status == AppointmentStatus.CANCELADO){
            throw new DomainException("Appointment already canceled");
        }
        if(this.status != AppointmentStatus.AGENDADO){
            throw new DomainException("Only scheduled appointment can be canceled");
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
