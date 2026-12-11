package com.focusflow.goal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record GoalRequest(
    @NotBlank (message = "標題不能為空")
    @Size(max=100, message = "目標名稱不能超過100個字")
    String title,

    @NotNull (message = "優先級不能為空")
    @Min(value = 1, message = "優先級最低為1")
    @Max(value = 3, message = "優先級最高為3")
    Integer priority,

    @NotNull(message = "請選擇目標分類")
    @Positive(message = "分類ID必須大於0")
    Long categoryId
) {
    
}
