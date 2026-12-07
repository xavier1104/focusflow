package com.focusflow.goal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository 
public class GoalRepository {
    private final List<Goal> goals = new ArrayList<>();
    
    private final AtomicLong idSequence = new AtomicLong(1);

    public Goal save(String title, int priority){
        Long id = idSequence.getAndIncrement();
        Goal goal = new Goal(id, title, priority);
        goals.add(goal);
        return goal;
    }

    public List<Goal> findAll(){
        return List.copyOf(goals);
    }
}
