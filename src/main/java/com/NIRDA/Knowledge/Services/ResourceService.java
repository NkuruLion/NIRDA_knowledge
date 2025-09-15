package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Project;
import com.NIRDA.Knowledge.Models.Resource;
import com.NIRDA.Knowledge.Models.enums.ResourceAvailability;
import com.NIRDA.Knowledge.Respository.ProjectRepository;
import com.NIRDA.Knowledge.Respository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ResourceService {
    private final ResourceRepository repo;
    private final ProjectRepository projectRepo;
    public ResourceService(ResourceRepository repo,ProjectRepository projectRepo) {
        this.repo = repo;
        this.projectRepo = projectRepo;
    }


    public List<Resource> getAll() { return repo.findAll(); }
    public Resource getById(UUID id) { return repo.findById(id).orElseThrow(); }
    public Resource create(Resource r) { return repo.save(r); }
    public Resource update(UUID id, Resource r) {
        Resource resource = getById(id);
        resource.setResourceName(r.getResourceName());
        resource.setResourceType(r.getResourceType());
        resource.setAvailabilityStatus(r.getAvailabilityStatus());
        resource.setCostPerHour(r.getCostPerHour());
        return repo.save(resource);
    }
    public void delete(UUID id) { repo.deleteById(id); }

    public Resource release(UUID resourceId) {
        Resource resource = getById(resourceId);
        if (resource.getAvailabilityStatus() != ResourceAvailability.ALLOCATED) {
            throw new IllegalStateException("Only allocated resources can be released");
        }

        resource.setAvailabilityStatus(ResourceAvailability.RELEASED);
        resource.setProject(null);
        return repo.save(resource);
    }

    public Resource allocate(UUID resourceId, UUID projectId) {
        Resource resource = getById(resourceId);
        if (resource.getAvailabilityStatus() != ResourceAvailability.AVAILABLE) {
            throw new IllegalStateException("Resource is not available for allocation");
        }

        Project project = projectRepo.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        resource.setAvailabilityStatus(ResourceAvailability.ALLOCATED);
        resource.setProject(project);
        return repo.save(resource);
    }
}
