package com.focusflow.goal;

public record GoalProgressResponse(
    Long goalId,
    Integer totalWeight,
    Integer completedWeight,
    Double progress
) {
    
}
