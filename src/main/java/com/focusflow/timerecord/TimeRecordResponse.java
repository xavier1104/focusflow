package com.focusflow.timerecord;

import java.time.LocalDateTime;

public record TimeRecordResponse(
    Long id,
    Long goalId,
    Integer durationMinutes,
    String note,
    LocalDateTime startedAt,
    LocalDateTime endedAt,
    LocalDateTime createdAt
) {
    public static TimeRecordResponse from(TimeRecordEntity entity){
        return new TimeRecordResponse(
            entity.getId(),
            entity.getGoal().getId(),
            entity.getDurationMinutes(),
            entity.getNote(),
            entity.getStartedAt(),
            entity.getEndedAt(),
            entity.getCreatedAt()
            );
    }
}
