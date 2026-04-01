package com.project.manager.infrastructure.persistence.repository.appointment;

import com.project.manager.infrastructure.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Long> {
  List<AppointmentEntity> findByUserId(Long userId);
  boolean existsByDateTime(LocalDateTime dateTime);
  List<AppointmentEntity> findByDateTimeBetween(LocalDateTime start, LocalDateTime end);
}
