package com.focusflow.timerecord;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.focusflow.goal.GoalEntity;
import com.focusflow.goal.GoalJpaRepository;
import com.focusflow.goal.GoalNotFoundException;
import java.util.List;

import jakarta.persistence.EntityManager;

@Service
public class TimeRecordService {
    private final TimeRecordRepository timeRecordRepository;
    private final GoalJpaRepository goalJpaRepository;
    private final EntityManager entityManager;

    public TimeRecordService(
        TimeRecordRepository timeRecordRepository,
        GoalJpaRepository goalJpaRepository,
        EntityManager entityManager
    ){
        this.timeRecordRepository = timeRecordRepository;
        this.goalJpaRepository = goalJpaRepository;
        this.entityManager = entityManager;
    }

    @Transactional
    public TimeRecordResponse createTimeRecord(
        Long goalId,
        TimeRecordRequest request
    ){
        GoalEntity goal = goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);

        TimeRecordEntity timeRecord = new TimeRecordEntity(
            goal,
            request.durationMinutes(),
            request.note(),
            request.startedAt(),
            request.endedAt()
        );

        TimeRecordEntity savedTimeRecord = timeRecordRepository.saveAndFlush(timeRecord);
        entityManager.refresh(savedTimeRecord);

        return TimeRecordResponse.from(savedTimeRecord);
    }

    @Transactional(readOnly = true)
    public List<TimeRecordResponse> getTimeRecords(
        Long goalId
    ){
         goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);
         
         return timeRecordRepository.findByGoal_Id(goalId)
            .stream()
            .map(TimeRecordResponse::from)
            .toList();
    }
}
