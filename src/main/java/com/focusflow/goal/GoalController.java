package com.focusflow.goal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.focusflow.common.ApiResponse;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping ("/api/v1/goals") 
public class GoalController {
    private final GoalService goalService;

    public GoalController(GoalService goalService){
        this.goalService = goalService;
    }

    @PostMapping 
    public ApiResponse<GoalResponse> createGoal(
        @Valid @RequestBody GoalRequest request
    ){
        GoalEntity goal = goalService.createGoal(request);
        
        return ApiResponse.success("建立目標成功", GoalResponse.from(goal));
    }

    @GetMapping 
    public ApiResponse<List<GoalResponse>> getAllGoals(){
        List<GoalResponse> goals = goalService.getAllGoals()
        .stream()
        .map(GoalResponse::from)
        .toList();

        return ApiResponse.success("取得目標成功", goals);
    }

    @PutMapping ("/{id}")
    public ApiResponse<GoalResponse> updateGoal(
        @PathVariable Long id,
        @Valid @RequestBody GoalRequest request
    ){
        GoalEntity goal = goalService.updateGoal(id, request);

        return ApiResponse.success("修改目標成功", GoalResponse.from(goal));
    }

    @DeleteMapping ("/{id}")
    public ApiResponse<Void> deleteGoal(@PathVariable Long id){
        goalService.deleteGoal(id);
        return ApiResponse.success("刪除目標成功", null);
    }

    @GetMapping("/{goalId}/progress")
    public ApiResponse<GoalProgressResponse> getGoalProgress(
        @PathVariable Long goalId
    ){
        GoalProgressResponse response = goalService.getGoalProgress(goalId);

        return ApiResponse.success("取得目標進度成功", response);
    }

    @GetMapping("/{goalId}/dashboard")
    public ApiResponse<GoalDashboardResponse> getGoalDashboard(
        @PathVariable Long goalId
    ){
        GoalDashboardResponse response = goalService.getGoalDashboard(goalId);

        return ApiResponse.success("取得目標儀表板成功", response);
    }

    @GetMapping("/{goalId}")
    public ApiResponse<GoalResponse> getGoal(
        @PathVariable Long goalId
    ){
        GoalResponse response = goalService.getGoalById(goalId);

        return ApiResponse.success("取得目標成功", response);
    }
}
