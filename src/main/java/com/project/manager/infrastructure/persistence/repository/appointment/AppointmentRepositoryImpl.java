package com.project.manager.infrastructure.persistence.repository.appointment;

import com.project.manager.infrastructure.persistence.mapper.AppointmentMapper;
import com.project.manager.domain.entities.Appointment;
import com.project.manager.domain.repositories.AppointmentRepository;
import com.project.manager.infrastructure.persistence.entity.AppointmentEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class AppointmentRepositoryImpl implements AppointmentRepository {

    private final AppointmentJpaRepository jpaRepository;
    private final AppointmentMapper mapper;

    public AppointmentRepositoryImpl(AppointmentJpaRepository jpaRepository, AppointmentMapper mapper){
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;

    }

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity entity = mapper.toEntity(appointment);
        return mapper.toDomain(jpaRepository.save(entity));
    }


    @Override
    public Optional<Appointment> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Appointment> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Appointment> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
    @Override
    public Boolean existsByDateTime(LocalDateTime dateTime) {
        return jpaRepository.existsByDateTime(dateTime);
    }

    @Override
    public List<Appointment> findByDateTimeBetween(LocalDateTime start, LocalDateTime end) {

        return jpaRepository.findByDateTimeBetween(start, end)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
