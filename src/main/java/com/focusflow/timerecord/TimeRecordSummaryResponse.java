package com.focusflow.timerecord;

public record TimeRecordSummaryResponse(
    Long goalId,
    Long totalDurationMinutes
) {
    
}
