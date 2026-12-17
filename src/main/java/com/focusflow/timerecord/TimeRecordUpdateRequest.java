package com.focusflow.timerecord;

import java.time.LocalDateTime;

import jakarta.validation.constraints.*;

public record TimeRecordUpdateRequest(
    @NotNull(message = "投入時間不能為空")
    @Positive(message = "投入時間必須大於0")
    Integer durationMinutes,

    @Size(max = 255, message = "備註不能超過255個字")
    String note,

    LocalDateTime startedAt,

    LocalDateTime endedAt
) {
    
}
