package com.focusflow.goal;

import java.time.LocalDateTime;

public record GoalResponse(
    Long id,
    String title,
    Integer priority,
    Long categoryId,
    String categoryName,
    LocalDateTime createdAt
) {
    public static GoalResponse from(GoalEntity entity){
        return new GoalResponse(
            entity.getId(), 
            entity.getTitle(), 
            entity.getPriority(),
            entity.getCategory().getId(),
            entity.getCategory().getName(), 
            entity.getCreatedAt()
        );
    }
}
