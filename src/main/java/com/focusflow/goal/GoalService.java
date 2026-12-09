package com.focusflow.goal;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.util.List;

@Service 
public class GoalService {
    private final GoalJpaRepository goalJpaRepository;

    public GoalService(GoalJpaRepository goalJpaRepository){
        this.goalJpaRepository = goalJpaRepository;
    }

    public GoalEntity createGoal(GoalRequest request){
        GoalEntity goal = new GoalEntity(
            request.title(),
            request.priority()
        );
        return goalJpaRepository.save(goal);
    }

    public List<GoalEntity> getAllGoals(){
        return goalJpaRepository.findAll();
    }

    @Transactional 
    public GoalEntity updateGoal(Long id, GoalRequest request){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new GoalNotFoundException("找不到目標"));
        goal.update(request.title(), request.priority());

        return goalJpaRepository.save(goal);
    }

    @Transactional 
    public void deleteGoal(Long id){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new GoalNotFoundException("找不到目標"));

        goalJpaRepository.delete(goal);
    }
}
