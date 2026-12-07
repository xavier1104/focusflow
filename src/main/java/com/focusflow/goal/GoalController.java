package com.focusflow.goal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.focusflow.common.ApiResponse;
import java.util.List;

@RestController
@RequestMapping ("/api/v1/goals") 
public class GoalController {
    private final GoalService goalService;

    public GoalController(GoalService goalService){
        this.goalService = goalService;
    }

    @PostMapping 
    public ApiResponse<GoalEntity> createGoal(
        @RequestBody GoalRequest request
    ){
        GoalEntity goal = goalService.createGoal(request);

        return ApiResponse.success("建立目標成功", goal);
    }

    @GetMapping 
    public ApiResponse<List<GoalEntity>> getAllGoals(){
        List<GoalEntity> goals = goalService.getAllGoals();
        return ApiResponse.success("取得目標成功", goals);
    }
}
