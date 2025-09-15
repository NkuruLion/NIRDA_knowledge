package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Project;
import com.NIRDA.Knowledge.Models.enums.ProjectStatus;
import com.NIRDA.Knowledge.Respository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ProjectService {
    private final ProjectRepository repo;

    public ProjectService(ProjectRepository repo) { this.repo = repo; }

    public List<Project> getAll() { return repo.findAll(); }
    public Project getById(UUID id) { return repo.findById(id).orElseThrow(); }
    public Project create(Project p) { return repo.save(p); }
    public Project update(UUID id, Project p) {
        Project project = getById(id);
        project.setCurrentStatus(p.getCurrentStatus());
        project.setCompletionPercentage(p.getCompletionPercentage());
        project.setBudgetAllocated(p.getBudgetAllocated());
        project.setResourcesAssigned(p.getResourcesAssigned());
        project.setStartDate(p.getStartDate());
        project.setEndDate(p.getEndDate());
        return repo.save(project);
    }
    public void delete(UUID id) { repo.deleteById(id); }

    public Project start(UUID id) {
        Project project = getById(id);
        if (project.getCurrentStatus() != ProjectStatus.APPROVED) {
            throw new IllegalStateException("Only approved projects can be started");
        }
        project.setCurrentStatus(ProjectStatus.IN_PROGRESS);
        project.setStartDate(LocalDate.now());
        return repo.save(project);
    }

    public Project complete(UUID id) {
        Project project = getById(id);
        if (project.getCurrentStatus() != ProjectStatus.IN_PROGRESS) {
            throw new IllegalStateException("Only in-progress projects can be completed");
        }
        project.setCurrentStatus(ProjectStatus.COMPLETED);
        project.setCompletionPercentage(100.0);
        project.setEndDate(LocalDate.now());
        return repo.save(project);
    }

    public Project updateProgress(UUID id, double percent) {
        Project project = getById(id);
        if (project.getCurrentStatus() != ProjectStatus.IN_PROGRESS) {
            throw new IllegalStateException("Progress can only be updated for in-progress projects");
        }
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Progress must be between 0 and 100");
        }
        project.setCompletionPercentage(percent);
        return repo.save(project);
    }
}
