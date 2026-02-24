package com.vinnytherobot.SchedulingSystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "scheduling")
public class Scheduling {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "O nome do professor é obrigatório")
    private String teacherName;

    @NotNull(message = "A data e hora são obrigatórias")
    @Future(message = "A data deve estar no futuro")
    private LocalDateTime datetime;

    @NotNull(message = "O tipo de sala é obrigatório")
    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @NotBlank(message = "A descrição é obrigatória")
    private String description;

    @NotNull(message = "O componente curricular é obrigatório")
    @Enumerated(EnumType.STRING)
    private CurricularComponent curricularComponent;

    @NotNull(message = "O tempo de uso é obrigatório")
    @Enumerated(EnumType.STRING)
    private UsageTime usageTime;
}