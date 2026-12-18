package com.focusflow.goal;

public record GoalDashboardResponse(
    Long goalId,
    String goalTitle,
    Double progress,
    Long totalDurationMinutes,
    Double totalDurationHours
) {
    
}
