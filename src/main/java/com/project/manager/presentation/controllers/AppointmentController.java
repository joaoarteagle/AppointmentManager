package com.project.manager.presentation.controllers;

import com.project.manager.application.dto.appointment.AppointmentResponseDTO;
import com.project.manager.application.dto.appointment.CreateAppointmentRequestDTO;
import com.project.manager.application.usecases.appointment.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private final CreateAppointmentUseCase createUseCase;
    private final CompleteAppointmentUseCase completeUseCase;
    private final CancelAppointmentUseCase cancelUseCase;
    private final GetDailyAppointmentUsecase getDailyUseCase;
    private final GetWeeklyAppointmentsUseCase getWeeklyUseCase;

    public AppointmentController(CreateAppointmentUseCase       createUseCase,
                                 CompleteAppointmentUseCase     completeUseCase,
                                 CancelAppointmentUseCase       cancelUseCase,
                                 GetDailyAppointmentUsecase     getDailyUseCase,
                                 GetWeeklyAppointmentsUseCase   getWeeklyUseCase){

        this.createUseCase = createUseCase;
        this.completeUseCase = completeUseCase;
        this.cancelUseCase = cancelUseCase;
        this.getDailyUseCase = getDailyUseCase;
        this.getWeeklyUseCase = getWeeklyUseCase;
    }

    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> create (
            @Valid @RequestBody CreateAppointmentRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(dto));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<AppointmentResponseDTO> complete (
            @PathVariable Long id
    ){
        return ResponseEntity.ok(completeUseCase.execute(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponseDTO> cancel(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(cancelUseCase.execute(id));
    }

    @GetMapping("/daily")
    public ResponseEntity<List<AppointmentResponseDTO>> getDaily(
            @RequestParam LocalDate date
            ){

        return ResponseEntity.ok(getDailyUseCase.execute(date));
    }

    @GetMapping("/weekly")
    public ResponseEntity<List<AppointmentResponseDTO>> getWeekly(
            @RequestParam LocalDate date
    ){
        return ResponseEntity.ok(getWeeklyUseCase.execute(date));
    }
    
}
