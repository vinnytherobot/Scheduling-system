package com.vinnytherobot.SchedulingSystem.dto;

import com.vinnytherobot.SchedulingSystem.model.CurricularComponent;
import com.vinnytherobot.SchedulingSystem.model.RoomType;
import com.vinnytherobot.SchedulingSystem.model.UsageTime;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SchedulingUpdateDTO {

    private String teacherName;

    @Enumerated(EnumType.STRING)
    private UsageTime usageTime;

    @Enumerated(EnumType.STRING)
    private CurricularComponent curricularComponent;

    private LocalDateTime datetime;
    private String description;
    private RoomType roomType;

}
