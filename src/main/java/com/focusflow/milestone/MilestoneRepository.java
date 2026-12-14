package com.focusflow.milestone;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MilestoneRepository extends JpaRepository<MilestoneEntity, Long>{
    List<MilestoneEntity> findByGoal_Id(Long goalId);
    List<MilestoneEntity> findByGoal_IdAndIdNot(Long goalId, Long milestoneId);
}
