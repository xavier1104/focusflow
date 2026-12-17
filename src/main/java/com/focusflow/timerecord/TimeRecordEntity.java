package com.focusflow.timerecord;

import java.time.LocalDateTime;


import com.focusflow.goal.GoalEntity;

import jakarta.persistence.*;

@Entity
@Table(name = "time_records")
public class TimeRecordEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "goal_id", nullable = false)
    private GoalEntity goal;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;

    private String note;

    @Column(name = "started_at")
    private LocalDateTime startedAt;
    
    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    @Column(
        name = "created_at",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    protected TimeRecordEntity(){}

    public TimeRecordEntity(
        GoalEntity goal,
        Integer durationMinutes,
        String note,
        LocalDateTime startedAt,
        LocalDateTime endedAt
    ){
        this.goal = goal;
        this.durationMinutes = durationMinutes;
        this.note = note;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
    }

    public Long getId(){
        return id;
    }

    public GoalEntity getGoal(){
        return goal;
    }

    public Integer getDurationMinutes(){
        return durationMinutes;
    }

    public String getNote(){
        return note;
    }

    public LocalDateTime getStartedAt(){
        return startedAt;
    }

    public LocalDateTime getEndedAt(){
        return endedAt;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void update(
        Integer durationMinutes,
        String note,
        LocalDateTime startedAt,
        LocalDateTime endedAt
    ){
        this.durationMinutes = durationMinutes;
        this.note = note;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
    }
}
