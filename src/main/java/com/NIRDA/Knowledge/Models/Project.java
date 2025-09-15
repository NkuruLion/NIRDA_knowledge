package com.NIRDA.Knowledge.Models;

import com.NIRDA.Knowledge.Models.enums.ProjectStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID projectId;

    @ManyToOne
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    @ManyToOne
    @JoinColumn(name = "assigned_staff_id")
    private User assignedStaff;

    private LocalDate startDate;
    private LocalDate endDate;

    private ProjectStatus currentStatus;
    private Double completionPercentage = 0.0;
    private Double budgetAllocated;
    private String resourcesAssigned;


    public Project() {
    }

    public Project(Application application, User assignedStaff, LocalDate startDate, LocalDate endDate, ProjectStatus currentStatus, Double completionPercentage, Double budgetAllocated, String resourcesAssigned) {
        this.application = application;
        this.assignedStaff = assignedStaff;
        this.startDate = startDate;
        this.endDate = endDate;
        this.currentStatus = currentStatus;
        this.completionPercentage = completionPercentage;
        this.budgetAllocated = budgetAllocated;
        this.resourcesAssigned = resourcesAssigned;
    }

    public UUID getProjectId() {
        return projectId;
    }

    public void setProjectId(UUID projectId) {
        this.projectId = projectId;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }

    public User getAssignedStaff() {
        return assignedStaff;
    }

    public void setAssignedStaff(User assignedStaff) {
        this.assignedStaff = assignedStaff;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public ProjectStatus getCurrentStatus() {
        return currentStatus;
    }
    public void setCurrentStatus(ProjectStatus currentStatus) {
        this.currentStatus = currentStatus;
    }

    public Double getCompletionPercentage() {
        return completionPercentage;
    }

    public void setCompletionPercentage(Double completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    public Double getBudgetAllocated() {
        return budgetAllocated;
    }

    public void setBudgetAllocated(Double budgetAllocated) {
        this.budgetAllocated = budgetAllocated;
    }

    public String getResourcesAssigned() {
        return resourcesAssigned;
    }

    public void setResourcesAssigned(String resourcesAssigned) {
        this.resourcesAssigned = resourcesAssigned;
    }
}
