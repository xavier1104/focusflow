package com.focusflow.timerecord;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeRecordRepository extends JpaRepository<TimeRecordEntity, Long> {
    List<TimeRecordEntity> findByGoal_Id(Long goalId);
}