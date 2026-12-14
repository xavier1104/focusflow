package com.focusflow.goal;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.focusflow.common.ApiResponse;

@RestController 
@RequestMapping ("/api/v1/goal_categories")
public class GoalCategoryController {
    private final GoalCategoryService goalCategoryService;

    public GoalCategoryController(GoalCategoryService goalCategoryService){
        this.goalCategoryService = goalCategoryService;
    }

    @GetMapping 
    public ApiResponse<List<GoalCategoryResponse>> getAllCategories(){
        List<GoalCategoryResponse> categories = goalCategoryService.getAllCategories();

        return ApiResponse.success("取得分類成功", categories);
    }
}
