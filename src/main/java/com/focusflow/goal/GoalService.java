package com.focusflow.goal;

import org.springframework.stereotype.Service;
import java.util.List;

@Service 
public class GoalService {
    private final GoalJpaRepository goalJpaRepository;

    public GoalService(GoalJpaRepository goalJpaRepository){
        this.goalJpaRepository = goalJpaRepository;
    }

    public GoalEntity createGoal(GoalRequest request){
        if(request.title() == null || request.title().isBlank()){
            throw new IllegalArgumentException("目標名稱不能為空");
        }

        GoalEntity goal = new GoalEntity(
            request.title(),
            request.priority()
        );
        return goalJpaRepository.save(goal);
    }

    public List<GoalEntity> getAllGoals(){
        return goalJpaRepository.findAll();
    }

    public GoalEntity updateGoal(Long id, GoalRequest request){
        if(request.title() == null || request.title().isBlank()){
            throw new IllegalArgumentException("目標名稱不能為空");
        }

        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("找不到目標"));
        goal.update(request.title(), request.priority());

        return goalJpaRepository.save(goal);
    }
}
