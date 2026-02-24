package com.vinnytherobot.SchedulingSystem.repository;

import com.vinnytherobot.SchedulingSystem.model.Scheduling;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface SchedulingRepository extends JpaRepository<Scheduling, UUID> {
    List<Scheduling> findByDatetimeBetween(LocalDateTime start, LocalDateTime end);
}
