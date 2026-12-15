package com.focusflow.milestone;

import jakarta.validation.constraints.NotNull;

public record MilestoneCompletedRequest(
    @NotNull(message = "完成狀態不可為空")
    Boolean completed
) {
    
}
