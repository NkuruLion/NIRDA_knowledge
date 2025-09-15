package com.NIRDA.Knowledge.Models;

import com.NIRDA.Knowledge.Models.enums.ResourceAvailability;
import com.NIRDA.Knowledge.Models.enums.ResourceType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "resources")
public class Resource {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Column(name = "resource_id", updatable = false, nullable = false)
    private UUID resourceId;

    @Enumerated(EnumType.STRING)
    private ResourceType resourceType;

    private String resourceName;
    @Enumerated(EnumType.STRING)
    private ResourceAvailability availabilityStatus = ResourceAvailability.AVAILABLE;
    private Double costPerHour;

    @ManyToOne
    @JoinColumn(name = "allocated_to_project")
    private Project project;


    public UUID getResourceId() {
        return resourceId;
    }

    public void setResourceId(UUID resourceId) {
        this.resourceId = resourceId;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public ResourceAvailability getAvailabilityStatus() {
        return availabilityStatus;
    }
    public void setAvailabilityStatus(ResourceAvailability availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public Double getCostPerHour() {
        return costPerHour;
    }

    public void setCostPerHour(Double costPerHour) {
        this.costPerHour = costPerHour;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Resource() {
    }

    public Resource(UUID resourceId, ResourceType resourceType, String resourceName, ResourceAvailability availabilityStatus, Double costPerHour, Project project) {
        this.resourceId = resourceId;
        this.resourceType = resourceType;
        this.resourceName = resourceName;
        this.availabilityStatus = availabilityStatus;
        this.costPerHour = costPerHour;
        this.project = project;
    }
}
