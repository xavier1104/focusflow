package com.focusflow.goal;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity 
@Table(name = "goal_categories")
public class GoalCategoryEntity {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 50, unique = true)
    private String name;

    @Column (
        name = "created_at",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    protected GoalCategoryEntity(){

    }

    public GoalCategoryEntity(String name){
        this.name = name;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}
