package com.focusflow.milestone;

import jakarta.validation.constraints.*;

public record MilestoneRequest(
    @NotBlank(message = "里程碑名字不能為空")
    @Size(max = 100, message = "里程碑名字不能超過100個字")
    String title,

    @NotNull(message = "權重不能為空")
    @Min(value = 1, message = "權重最低為1")
    @Max(value = 100, message = "權重最高為100")
    Integer weight
) {}
