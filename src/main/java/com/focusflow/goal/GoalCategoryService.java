package com.focusflow.goal;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service 
public class GoalCategoryService{
    private final GoalCategoryRepository goalCategoryRepository;

    public GoalCategoryService(
        GoalCategoryRepository goalCategoryRepository
    ){
        this.goalCategoryRepository = goalCategoryRepository;
    }

    @Transactional (readOnly = true)
    public List<GoalCategoryResponse> getAllCategories(){
        return goalCategoryRepository.findAll()
            .stream()
            .map(GoalCategoryResponse::from)
            .toList();
    }
}