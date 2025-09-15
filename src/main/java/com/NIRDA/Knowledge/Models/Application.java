package com.NIRDA.Knowledge.Models;

import com.NIRDA.Knowledge.Models.enums.ApplicationStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Column(name = "application_id", updatable = false, nullable = false)
    private UUID applicationId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    @ManyToOne
    @JoinColumn(name = "sector_id", nullable = false)
    private Sector sector;

    private String applicationType;
    private String title;
    private String description;


    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String priorityLevel;

    @CreationTimestamp
    private LocalDate submittedDate;
    private LocalDate reviewDate;
    private Integer estimatedDuration;
    private Double budgetRequested;

    public Application() {
    }

    public Application(UUID applicationId, User user, Sector sector, String applicationType, String title, String description, ApplicationStatus status, String priorityLevel, LocalDate submittedDate, LocalDate reviewDate, Integer estimatedDuration, Double budgetRequested) {
        this.applicationId = applicationId;
        this.user = user;
        this.sector = sector;
        this.applicationType = applicationType;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priorityLevel = priorityLevel;
        this.submittedDate = submittedDate;
        this.reviewDate = reviewDate;
        this.estimatedDuration = estimatedDuration;
        this.budgetRequested = budgetRequested;
    }

    public UUID getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(UUID applicationId) {
        this.applicationId = applicationId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public LocalDate getSubmittedDate() {
        return submittedDate;
    }

    public void setSubmittedDate(LocalDate submittedDate) {
        this.submittedDate = submittedDate;
    }

    public LocalDate getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(LocalDate reviewDate) {
        this.reviewDate = reviewDate;
    }

    public Integer getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(Integer estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public Double getBudgetRequested() {
        return budgetRequested;
    }

    public void setBudgetRequested(Double budgetRequested) {
        this.budgetRequested = budgetRequested;
    }
}
