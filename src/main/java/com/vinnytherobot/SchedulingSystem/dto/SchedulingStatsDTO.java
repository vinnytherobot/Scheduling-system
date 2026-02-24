package com.vinnytherobot.SchedulingSystem.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SchedulingStatsDTO {
    private long totalThisMonth;

    private String teacherMost;
    private long teacherMostCount;

    private String teacherLeast;
    private long teacherLeastCount;

    private int weekMost;
    private long weekMostCount;

    private int weekLeast;
    private long weekLeastCount;

    private String dayMost;
    private long dayMostCount;
}
