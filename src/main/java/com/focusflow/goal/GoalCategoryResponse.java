package com.focusflow.goal;

public record GoalCategoryResponse(
    Long id,
    String name
) {
    public static GoalCategoryResponse from(GoalCategoryEntity entity){
        return new GoalCategoryResponse(
            entity.getId(),
            entity.getName()
        );
    }
}