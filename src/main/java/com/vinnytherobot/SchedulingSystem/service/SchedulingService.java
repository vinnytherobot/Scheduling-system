package com.vinnytherobot.SchedulingSystem.service;

import com.vinnytherobot.SchedulingSystem.dto.SchedulingStatsDTO;
import com.vinnytherobot.SchedulingSystem.dto.SchedulingUpdateDTO;
import com.vinnytherobot.SchedulingSystem.exception.ResourceNotFoundException;
import com.vinnytherobot.SchedulingSystem.model.Scheduling;
import com.vinnytherobot.SchedulingSystem.repository.SchedulingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.WeekFields;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchedulingService {
    private final SchedulingRepository schedulingRepository;

    // Register a new scheduling
    public Scheduling createScheduling(Scheduling scheduling) {
        return schedulingRepository.save(scheduling);
    }

    // List all scheduling
    public List<Scheduling> getAll() {
        return schedulingRepository.findAll();
    }

    // List all today schedulings
    public List<Scheduling> getTodaySchedulings() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        return schedulingRepository.findByDatetimeBetween(startOfDay, endOfDay);
    }

    // Update a scheduling by ID
    public Scheduling updatePartial(UUID id, SchedulingUpdateDTO updateData) {
        Scheduling scheduling = schedulingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheduling not found")
                );

        if (updateData.getTeacherName() != null) {
            scheduling.setTeacherName(updateData.getTeacherName());
        }

        if (updateData.getDatetime() != null) {
            scheduling.setDatetime(updateData.getDatetime());
        }

        if (updateData.getDescription() != null) {
            scheduling.setDescription(updateData.getDescription());
        }

        if (updateData.getRoomType() != null) {
            scheduling.setRoomType(updateData.getRoomType());
        }

        if (updateData.getCurricularComponent() != null) {
            scheduling.setCurricularComponent(updateData.getCurricularComponent());
        }

        if (updateData.getUsageTime() != null) {
            scheduling.setUsageTime(updateData.getUsageTime());
        }

        return schedulingRepository.save(scheduling);
    }

    // Get a scheduling by ID
    public Scheduling getById(UUID id) {
        return schedulingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agendamento não encontrado"));
    }

    // Delete a scheduling
    public void delete(UUID id) {
        Scheduling scheduling = schedulingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agendamento não encontrado"));

        schedulingRepository.delete(scheduling);
    }

    // General statistics for the month
    public SchedulingStatsDTO getMonthlyStats() {

        LocalDate now = LocalDate.now();

        LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = now.withDayOfMonth(now.lengthOfMonth()).atTime(LocalTime.MAX);

        List<Scheduling> schedulings =
                schedulingRepository.findByDatetimeBetween(startOfMonth, endOfMonth);

        long total = schedulings.size();

        if (schedulings.isEmpty()) {
            return SchedulingStatsDTO.builder()
                    .totalThisMonth(0)
                    .build();
        }

        // Group by teacher
        Map<String, Long> teacherCount = schedulings.stream()
                .collect(Collectors.groupingBy(
                        Scheduling::getTeacherName,
                        Collectors.counting()
                ));

        String teacherMost = Collections.max(teacherCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        long teacherMostCount = teacherCount.get(teacherMost);

        String teacherLeast = Collections.min(teacherCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        long teacherLeastCount = teacherCount.get(teacherLeast);

        // Group by week of the month
        WeekFields weekFields = WeekFields.of(Locale.getDefault());

        Map<Integer, Long> weekCount = schedulings.stream()
                .collect(Collectors.groupingBy(
                        s -> s.getDatetime().get(weekFields.weekOfMonth()),
                        Collectors.counting()
                ));

        int weekMost = Collections.max(weekCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        long weekMostCount = weekCount.get(weekMost);

        int weekLeast = Collections.min(weekCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        long weekLeastCount = weekCount.get(weekLeast);

        // Group by day
        Map<LocalDate, Long> dayCount = schedulings.stream()
                .collect(Collectors.groupingBy(
                        s -> s.getDatetime().toLocalDate(),
                        Collectors.counting()
                ));

        LocalDate dayMost = Collections.max(dayCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        long dayMostCount = dayCount.get(dayMost);

        return SchedulingStatsDTO.builder()
                .totalThisMonth(total)
                .teacherMost(teacherMost)
                .teacherMostCount(teacherMostCount)
                .teacherLeast(teacherLeast)
                .teacherLeastCount(teacherLeastCount)
                .weekMost(weekMost)
                .weekMostCount(weekMostCount)
                .weekLeast(weekLeast)
                .weekLeastCount(weekLeastCount)
                .dayMost(dayMost.toString())
                .dayMostCount(dayMostCount)
                .build();
    }
}
