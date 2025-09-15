package com.NIRDA.Knowledge.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "sectors")

@Getter
@Setter
public class Sector {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Column(name = "sector_id", updatable = false, nullable = false)
    private UUID sectorId;

    private String sectorName;
    private String description;
    private String requirements;
    private String complianceStandards;

    public Sector() {

    }

    public Sector(UUID sectorId, String sectorName, String description, String requirements, String complianceStandards) {
        this.sectorId = sectorId;
        this.sectorName = sectorName;
        this.description = description;
        this.requirements = requirements;
        this.complianceStandards = complianceStandards;
    }

    public UUID getSectorId() {
        return sectorId;
    }

    public void setSectorId(UUID sectorId) {
        this.sectorId = sectorId;
    }

    public String getSectorName() {
        return sectorName;
    }

    public void setSectorName(String sectorName) {
        this.sectorName = sectorName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getComplianceStandards() {
        return complianceStandards;
    }

    public void setComplianceStandards(String complianceStandards) {
        this.complianceStandards = complianceStandards;
    }
}
