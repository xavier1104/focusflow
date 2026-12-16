package com.focusflow.timerecord;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.focusflow.common.ApiResponse;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/v1/goals/{goalId}/time-records")
public class TimeRecordController {
    private final TimeRecordService timeRecordService;

    public TimeRecordController(TimeRecordService timeRecordService){
        this.timeRecordService = timeRecordService;
    }

    @GetMapping
    public ApiResponse<List<TimeRecordResponse>> getTimeRecords(
        @PathVariable Long goalId
    ){
        List<TimeRecordResponse> timeRecords = timeRecordService.getTimeRecords(goalId);

        return ApiResponse.success("取得時間記錄成功", timeRecords);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<TimeRecordResponse> createTimeRecord(
        @PathVariable Long goalId,
        @Valid @RequestBody TimeRecordRequest request
    ){
        TimeRecordResponse response = timeRecordService.createTimeRecord(goalId, request);

        return ApiResponse.success("建立時間記錄成功", response);
    }
}
