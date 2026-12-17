package com.focusflow.timerecord;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.focusflow.goal.GoalEntity;
import com.focusflow.goal.GoalJpaRepository;
import com.focusflow.goal.GoalNotFoundException;

import java.time.LocalDateTime;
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
        validateTimeRange(request.startedAt(), request.endedAt());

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

    @Transactional(readOnly = true)
    public TimeRecordSummaryResponse getTimeRecordSummary(
        Long goalId
    ){
        goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);

        Long totalDurationMinutes = 
            timeRecordRepository.sumDurationByGoalId(goalId);

        return new TimeRecordSummaryResponse(goalId, totalDurationMinutes);
    }

    @Transactional
    public void deleteTimeRecord(
        Long goalId,
        Long timeRecordId
    ){
        goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);

        TimeRecordEntity timeRecord = timeRecordRepository.findById(timeRecordId)
            .filter(item -> item.getGoal().getId().equals(goalId))
            .orElseThrow(TimeRecordNotFoundException::new);

        timeRecordRepository.delete(timeRecord);
    }

    @Transactional
    public TimeRecordResponse updateTimeRecord(
        Long goalId,
        Long timeRecordId,
        TimeRecordUpdateRequest request
    ){
        validateTimeRange(request.startedAt(), request.endedAt());

        goalJpaRepository.findById(goalId).orElseThrow(GoalNotFoundException::new);

        TimeRecordEntity timeRecord = timeRecordRepository.findById(timeRecordId)
            .filter(item -> item.getGoal().getId().equals(goalId))
            .orElseThrow(TimeRecordNotFoundException::new);

        timeRecord.update(
            request.durationMinutes(),
            request.note(),
            request.startedAt(),
            request.endedAt()
        );

        TimeRecordEntity savedTimeRecord = timeRecordRepository.saveAndFlush(timeRecord);
        entityManager.refresh(savedTimeRecord);

        return TimeRecordResponse.from(savedTimeRecord);
    }

    private void validateTimeRange(
        LocalDateTime startedAt,
        LocalDateTime endedAt
    ){
        if(startedAt != null && endedAt != null
            && endedAt.isBefore(startedAt)
        ){
            throw new IllegalArgumentException("結束時間不可早於開始時間");
        }
    }
}
