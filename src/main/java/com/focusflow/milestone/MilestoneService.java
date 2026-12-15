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
            .orElseThrow(() -> new GoalNotFoundException());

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
        entityManager.refresh(savedMilestone);

        return MilestoneResponse.from(savedMilestone);
    }

    @Transactional
    public MilestoneResponse updateMilestone(
        Long goalId,
        Long milestoneId,
        MilestoneRequest request
    ){
       goalJpaRepository.findById(goalId)
            .orElseThrow(() -> new GoalNotFoundException());

        MilestoneEntity milestone = milestoneRepository.findById(milestoneId)
            .filter(item -> item.getGoal().getId().equals(goalId))
            .orElseThrow(() -> new MilestoneNotFoundException());

        List<MilestoneEntity> otherMilestones = 
            milestoneRepository.findByGoal_IdAndIdNot(goalId, milestoneId);

        int currentWeight = otherMilestones
            .stream()
            .mapToInt(MilestoneEntity::getWeight)
            .sum();

        int newTotalWeight = currentWeight + request.weight();

        if(newTotalWeight > 100){
            throw new IllegalArgumentException("里程碑總和權重不能超過100");
        }

        milestone.update(request.title(), request.weight());
        MilestoneEntity savedMilestone = milestoneRepository.saveAndFlush(milestone);

        entityManager.refresh(savedMilestone);

        return MilestoneResponse.from(savedMilestone);
    }

    @Transactional
    public void deleteMilestone(
        Long goalId,
        Long milestoneId
    ){
        goalJpaRepository.findById(goalId)
            .orElseThrow(() -> new GoalNotFoundException());

        MilestoneEntity milestone = milestoneRepository.findById(milestoneId)
            .filter(item -> item.getGoal().getId().equals(goalId))
            .orElseThrow(() -> new MilestoneNotFoundException());

        milestoneRepository.delete(milestone);
    }

    @Transactional
    public MilestoneResponse updateMilestoneCompleted(
        Long goalId,
        Long milestoneId,
        MilestoneCompletedRequest request
    ){
        goalJpaRepository.findById(goalId)
            .orElseThrow(() -> new GoalNotFoundException());

        MilestoneEntity milestone = milestoneRepository.findById(milestoneId)
            .filter(item -> item.getGoal().getId().equals(goalId))
            .orElseThrow(() -> new MilestoneNotFoundException());

        milestone.updateCompleted(request.completed());

        MilestoneEntity savedMilestone = milestoneRepository.saveAndFlush(milestone);

        return MilestoneResponse.from(savedMilestone);
    }
}
