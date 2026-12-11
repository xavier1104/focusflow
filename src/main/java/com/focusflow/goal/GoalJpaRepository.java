package com.focusflow.goal;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoalJpaRepository 
    extends JpaRepository<GoalEntity, Long> {

    @Override
    @EntityGraph(attributePaths = "category")
    List<GoalEntity> findAll();
}
