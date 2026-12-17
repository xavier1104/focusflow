package com.focusflow.timerecord;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    @GetMapping("/summary")
    public ApiResponse<TimeRecordSummaryResponse> getTimeRecordSummary(
        @PathVariable Long goalId
    ){
        TimeRecordSummaryResponse response = timeRecordService.getTimeRecordSummary(goalId);

        return ApiResponse.success("取得時間統計成功", response);
    }

    @DeleteMapping("/{timeRecordId}")
    public ApiResponse<Void> deleteTimeRecord(
        @PathVariable Long goalId,
        @PathVariable Long timeRecordId
    ){
        timeRecordService.deleteTimeRecord(goalId, timeRecordId);

        return ApiResponse.success("刪除時間記錄成功", null);
    }

    @PutMapping("/{timeRecordId}")
    public ApiResponse<TimeRecordResponse> updateTimeRecord(
        @PathVariable Long goalId,
        @PathVariable Long timeRecordId,
        @Valid @RequestBody TimeRecordUpdateRequest request
    ){
        TimeRecordResponse response = timeRecordService.updateTimeRecord(goalId, timeRecordId, request);

        return ApiResponse.success("更新時間記錄成功", response);
    }
}
