package com.project.manager.domain.enums;

public enum AppointmentStatus {
    AGENDADO("AGENDADO"),
    CANCELADO("CANCELADO"),
    CONCLUIDO("CONCLUIDO");

    private final String status;

    AppointmentStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

}
