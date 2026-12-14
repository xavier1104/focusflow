package milestone;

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
}
