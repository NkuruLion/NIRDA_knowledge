package com.NIRDA.Knowledge.Models;

import com.NIRDA.Knowledge.Models.enums.MilestoneStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "milestones")
public class Milestone {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    @Column(name = "milestone_id", updatable = false, nullable = false)
    private UUID milestoneId;


    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    private String milestoneName;
    private String description;

    private LocalDate dueDate;
    private LocalDate completionDate;

    @Enumerated(EnumType.STRING)
    private MilestoneStatus status= MilestoneStatus.PENDING;

    public Milestone() {
    }

    public Milestone(Project project, String milestoneName, String description, LocalDate dueDate, LocalDate completionDate, MilestoneStatus status) {
        this.project = project;
        this.milestoneName = milestoneName;
        this.description = description;
        this.dueDate = dueDate;
        this.completionDate = completionDate;
        this.status = status;
    }

    public UUID getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(UUID milestoneId) {
        this.milestoneId = milestoneId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(LocalDate completionDate) {
        this.completionDate = completionDate;
    }

    public MilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(MilestoneStatus status) {
        this.status = status;
    }
}
