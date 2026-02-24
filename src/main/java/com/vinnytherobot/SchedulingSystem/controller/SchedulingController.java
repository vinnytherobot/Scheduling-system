package com.vinnytherobot.SchedulingSystem.controller;

import com.vinnytherobot.SchedulingSystem.dto.ApiResponse;
import com.vinnytherobot.SchedulingSystem.dto.SchedulingStatsDTO;
import com.vinnytherobot.SchedulingSystem.dto.SchedulingUpdateDTO;
import com.vinnytherobot.SchedulingSystem.model.Scheduling;
import com.vinnytherobot.SchedulingSystem.service.SchedulingService;
import com.vinnytherobot.SchedulingSystem.utils.ResponseUtil;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/schedulings")
@RequiredArgsConstructor
public class SchedulingController {

    private final SchedulingService schedulingService;

    // Create a new scheduling
    @PostMapping
    public ResponseEntity<ApiResponse<Scheduling>> registerNewScheduling(
            @Valid
            @RequestBody Scheduling schedulingData) {

        Scheduling newScheduling = schedulingService.createScheduling(schedulingData);

        return ResponseUtil.success(
                newScheduling,
                "Agendamento criado com sucesso para: " + newScheduling.getRoomType()
        );
    }

    // List all schedulings
    @GetMapping
    public ResponseEntity<ApiResponse<List<Scheduling>>> getAllSchedulings() {

        List<Scheduling> list = schedulingService.getAll();

        return ResponseUtil.success(
                list,
                list.isEmpty()
                        ? "Não há agendamentos no momento"
                        : "Todos os agendamentos disponíveis"
        );
    }

    // Update scheduling by ID
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Scheduling>> updateScheduling(
            @Valid
            @PathVariable UUID id,
            @RequestBody SchedulingUpdateDTO updateData) {

        Scheduling updated = schedulingService.updatePartial(id, updateData);

        return ResponseUtil.success(updated, "Agendamento atualizado com sucesso!");
    }

    // List today's schedulings
    @GetMapping("/today")
    public ResponseEntity<ApiResponse<List<Scheduling>>> getTodaySchedulings() {

        List<Scheduling> list = schedulingService.getTodaySchedulings();

        return ResponseUtil.success(
                list,
                list.isEmpty()
                        ? "Não há agendamentos para hoje"
                        : "Agendamentos de hoje"
        );
    }

    // Show monthly stats
    @GetMapping("/stats/month")
    public ResponseEntity<ApiResponse<SchedulingStatsDTO>> getMonthlyStats() {

        SchedulingStatsDTO stats = schedulingService.getMonthlyStats();

        return ResponseUtil.success(stats, "Estatísticas do mês atual");
    }

    // Delete scheduling
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteScheduling(@PathVariable UUID id) {

        schedulingService.delete(id);

        return ResponseUtil.success(null, "Agendamento deletado com sucesso!");
    }
}