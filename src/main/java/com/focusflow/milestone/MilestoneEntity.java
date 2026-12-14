package com.focusflow.milestone;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.focusflow.goal.GoalEntity;

import jakarta.persistence.*;
@Entity 
@Table(name = "milestones")
public class MilestoneEntity {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "goal_id", nullable = false)
    private GoalEntity goal;

    @Column (nullable = false)
    private String title;

    @Column (nullable = false)
    private Integer weight;

    @Column(
        name = "created_at",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    protected MilestoneEntity(){}

    public MilestoneEntity(
        GoalEntity goal,
        String title,
        Integer weight
    ){
        this.goal = goal;
        this.title = title;
        this.weight = weight;
    }

    public GoalEntity getGoal(){
        return goal;
    }

    public Long getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public Integer getWeight(){
        return weight;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void update(String title, Integer weight){
        this.title = title;
        this.weight = weight;
    }
}
