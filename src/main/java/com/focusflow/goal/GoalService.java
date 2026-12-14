package com.focusflow.goal;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service 
public class GoalService {
    private final GoalJpaRepository goalJpaRepository;
    private final GoalCategoryRepository goalCategoryRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public GoalService(
        GoalJpaRepository goalJpaRepository, 
        GoalCategoryRepository goalCategoryRepository
    ){
        this.goalJpaRepository = goalJpaRepository;
        this.goalCategoryRepository = goalCategoryRepository;    
    }

    @Transactional
    public GoalEntity createGoal(GoalRequest request){
        GoalCategoryEntity category = goalCategoryRepository
            .findById(request.categoryId())
            .orElseThrow(() -> new GoalCategoryNotFoundException("找不到目標分類"));

        GoalEntity goal = new GoalEntity(
            request.title(),
            request.priority(),
            category
        );

        GoalEntity savedGoal = goalJpaRepository.saveAndFlush(goal);

        entityManager.refresh(savedGoal);

        return savedGoal;
    }

    public List<GoalEntity> getAllGoals(){
        return goalJpaRepository.findAll();
    }

    @Transactional 
    public GoalEntity updateGoal(Long id, GoalRequest request){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new GoalNotFoundException("找不到目標"));
        GoalCategoryEntity category = goalCategoryRepository.findById(request.categoryId()).orElseThrow(() -> new GoalCategoryNotFoundException("找不到目標分類"));
        goal.update(request.title(), request.priority(), category);

        return goalJpaRepository.save(goal);
    }

    @Transactional 
    public void deleteGoal(Long id){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new GoalNotFoundException("找不到目標"));

        goalJpaRepository.delete(goal);
    }
}
