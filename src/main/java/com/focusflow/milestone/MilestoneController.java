package com.focusflow.milestone;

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
@RequestMapping("/api/v1/goals/{goalId}/milestones")
public class MilestoneController {
    private final MilestoneService milestoneService;

    public MilestoneController(MilestoneService milestoneService){
        this.milestoneService = milestoneService;
    }

    @GetMapping
    public ApiResponse<List<MilestoneResponse>> getMilestones(
        @PathVariable Long goalId
    ){
        List<MilestoneResponse> milestones = milestoneService.getMilestonesByGoalId(goalId);
        return ApiResponse.success("取得里程碑成功", milestones);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<MilestoneResponse> createMilestone(
        @PathVariable Long goalId,
        @Valid @RequestBody MilestoneRequest request
    ){
        MilestoneResponse response = milestoneService.createMilestone(goalId, request);
        return ApiResponse.success("建立里程碑成功", response);
    }
}
