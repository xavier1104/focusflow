package com.focusflow.milestone;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

import com.focusflow.goal.GoalEntity;
import com.focusflow.goal.GoalJpaRepository;
import com.focusflow.goal.GoalNotFoundException;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class MilestoneService {
    private final MilestoneRepository milestoneRepository;
    private final GoalJpaRepository goalJpaRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public MilestoneService(
        MilestoneRepository milestoneRepository,
        GoalJpaRepository goalJpaRepository
    ){
        this.milestoneRepository = milestoneRepository;
        this.goalJpaRepository = goalJpaRepository;
    }

    @Transactional(readOnly = true)
    public List<MilestoneResponse> getMilestonesByGoalId(Long goalId){
        return milestoneRepository.findByGoal_Id(goalId)
                .stream()
                .map(MilestoneResponse::from)
                .toList();
    }

    @Transactional
    public MilestoneResponse createMilestone(
        Long goalId,
        MilestoneRequest request
    ){
        GoalEntity goal = goalJpaRepository.findById(goalId)
            .orElseThrow(() -> new GoalNotFoundException("找不到目標"));

        List<MilestoneEntity> milestones = 
            milestoneRepository.findByGoal_Id(goalId);

        int currentWeight = milestones.stream()
            .mapToInt(MilestoneEntity::getWeight)
            .sum();

        int newTotalWeight = currentWeight + request.weight();
        if(newTotalWeight > 100){
            throw new IllegalArgumentException("里程碑權重總和不能超過100");
        }

        MilestoneEntity milestone = new MilestoneEntity(
            goal,
            request.title(),
            request.weight()
        );

        MilestoneEntity savedMilestone = milestoneRepository.saveAndFlush(milestone);
        entityManager.refresh(milestone);

        return MilestoneResponse.from(savedMilestone);
    }
}
