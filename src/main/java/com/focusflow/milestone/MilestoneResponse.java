package com.focusflow.milestone;

import java.time.LocalDateTime;

public record MilestoneResponse(
    Long id,
    Long goalId,
    String title,
    Integer weight,
    LocalDateTime createdAt
) {
    public static MilestoneResponse from(MilestoneEntity entity){
        return new MilestoneResponse(
            entity.getId(), 
            entity.getGoal().getId(), 
            entity.getTitle(),
            entity.getWeight(),
            entity.getCreatedAt()
        );
    }
}
