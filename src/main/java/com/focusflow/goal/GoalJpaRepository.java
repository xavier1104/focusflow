package com.focusflow.goal;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GoalJpaRepository 
    extends JpaRepository<GoalEntity, Long> {

    
}
