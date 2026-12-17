package com.focusflow.timerecord;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TimeRecordRepository extends JpaRepository<TimeRecordEntity, Long> {
    List<TimeRecordEntity> findByGoal_Id(Long goalId);

    @Query("""
            select coalesce(sum(t.durationMinutes), 0)
            from TimeRecordEntity t
            where t.goal.id = :goalId
    """)
    Long sumDurationByGoalId(@Param("goalId") Long goalId);
}