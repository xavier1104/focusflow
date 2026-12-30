package com.focusflow.goal;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import com.focusflow.milestone.MilestoneEntity;
import com.focusflow.milestone.MilestoneRepository;
import com.focusflow.timerecord.TimeRecordRepository;

import java.util.List;

@Service 
public class GoalService {
    private final GoalJpaRepository goalJpaRepository;
    private final GoalCategoryRepository goalCategoryRepository;
    private final MilestoneRepository milestoneRepository;
    private final TimeRecordRepository timeRecordRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public GoalService(
        GoalJpaRepository goalJpaRepository, 
        GoalCategoryRepository goalCategoryRepository,
        MilestoneRepository milestoneRepository,
        TimeRecordRepository timeRecordRepository
    ){
        this.goalJpaRepository = goalJpaRepository;
        this.goalCategoryRepository = goalCategoryRepository;    
        this.milestoneRepository = milestoneRepository;
        this.timeRecordRepository = timeRecordRepository;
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

    @Transactional(readOnly = true)
    public GoalResponse getGoalById(Long id){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()->new GoalNotFoundException());

        return GoalResponse.from(goal);
    }

    @Transactional 
    public GoalEntity updateGoal(Long id, GoalRequest request){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new GoalNotFoundException());
        GoalCategoryEntity category = goalCategoryRepository.findById(request.categoryId()).orElseThrow(() -> new GoalCategoryNotFoundException("找不到目標分類"));
        goal.update(request.title(), request.priority(), category);

        return goalJpaRepository.save(goal);
    }

    @Transactional 
    public void deleteGoal(Long id){
        GoalEntity goal = goalJpaRepository.findById(id).orElseThrow(()-> new GoalNotFoundException());

        goalJpaRepository.delete(goal);
    }

    @Transactional(readOnly = true)
    public GoalProgressResponse getGoalProgress(Long goalId){
        goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);

        List<MilestoneEntity> milestones = milestoneRepository.findByGoal_Id(goalId);

        int totalWeight = milestones
            .stream()
            .mapToInt(MilestoneEntity::getWeight)
            .sum();

        int completedWeight = milestones
            .stream()
            .filter(milestone->Boolean.TRUE.equals(milestone.getCompleted()))
            .mapToInt(MilestoneEntity::getWeight)
            .sum();

        double progress = totalWeight == 0 ? 0.0 : Math.round(completedWeight * 10000.0 / totalWeight) / 100.0;

        return new GoalProgressResponse(
            goalId,
            totalWeight,
            completedWeight,
            progress
        );
    }

    @Transactional(readOnly = true)
    public GoalDashboardResponse getGoalDashboard(Long goalId){
        GoalEntity goal = goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);

        GoalProgressResponse goalProgress = getGoalProgress(goalId);

        Long totalDurationMinutes = timeRecordRepository.sumDurationByGoalId(goalId);
        Double totalDurationHours = Math.round(totalDurationMinutes / 60.0 * 100.0) / 100.0;
        
        return new GoalDashboardResponse(
            goal.getId(),
            goal.getTitle(),
            goalProgress.progress(),
            totalDurationMinutes,
            totalDurationHours
        );
    }
}
