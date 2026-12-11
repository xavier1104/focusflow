package com.focusflow.goal;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity 
@Table (name="goals")
public class GoalEntity {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 255)
    private String title;

    @Column (nullable = false)
    private Integer priority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private GoalCategoryEntity category;

    @Column (
        name = "created_at",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    protected GoalEntity(){}

    public GoalEntity(String title, Integer priority, GoalCategoryEntity category){
        this.title = title;
        this.priority = priority;
        this.category = category;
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

    public GoalCategoryEntity getCategory(){
        return category;
    }

    public void update(String title, Integer priority, GoalCategoryEntity category){
        this.title = title;
        this.priority = priority;
        this.category = category;
    }
}
