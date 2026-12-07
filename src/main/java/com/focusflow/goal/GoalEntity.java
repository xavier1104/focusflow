package com.focusflow.goal;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity 
@Table (name="goals")
public class GoalEntity {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @Column (nullable = false, length = 255)
    private String title;

    @Column (nullable = false)
    private Integer priority;

    @Column (
        name = "created_at",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    protected GoalEntity(){}

    public GoalEntity(String title, Integer priority){
        this.title = title;
        this.priority = priority;
    }

    public Long getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public Integer getPriority(){
        return priority;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void update(String title, Integer priority){
        this.title = title;
        this.priority = priority;
    }
}
