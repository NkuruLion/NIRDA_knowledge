package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Project;
import com.NIRDA.Knowledge.Models.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {

    long countByAssignedStaff_EmailAndCurrentStatus(String email, ProjectStatus status);

    long countByCurrentStatus(ProjectStatus status);
}
