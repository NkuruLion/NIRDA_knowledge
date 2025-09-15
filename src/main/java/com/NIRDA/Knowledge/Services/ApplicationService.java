package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Application;
import com.NIRDA.Knowledge.Models.enums.ApplicationStatus;
import com.NIRDA.Knowledge.Respository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ApplicationService {
    private final ApplicationRepository repo;
    public ApplicationService(ApplicationRepository repo) { this.repo = repo; }

    public List<Application> getAll() { return repo.findAll(); }
    public Application getById(UUID id) { return repo.findById(id).orElseThrow(); }
    public Application create(Application app) { return repo.save(app); }
    public Application update(UUID id, Application a) {
        Application app = getById(id);
        app.setTitle(a.getTitle());
        app.setDescription(a.getDescription());
        app.setStatus(a.getStatus());
        app.setPriorityLevel(a.getPriorityLevel());
        return repo.save(app);
    }
    public void delete(UUID id) { repo.deleteById(id); }

    public Application approve(UUID id) {
        Application app = getById(id);
        if (app.getStatus() != ApplicationStatus.PENDING &&
                app.getStatus() != ApplicationStatus.IN_PROGRESS) {
            throw new IllegalStateException("Only pending or in-progress applications can be approved");
        }
        app.setStatus(ApplicationStatus.APPROVED);
        app.setReviewDate(LocalDate.now());
        return repo.save(app);
    }

    public Application reject(UUID id) {
        Application app = getById(id);
        if (app.getStatus() != ApplicationStatus.PENDING &&
                app.getStatus() != ApplicationStatus.IN_PROGRESS) {
            throw new IllegalStateException("Only pending or in-progress applications can be rejected");
        }
        app.setStatus(ApplicationStatus.REJECTED);
        app.setReviewDate(LocalDate.now());
        return repo.save(app);
    }

    public Application complete(UUID id) {
        Application app = getById(id);
        if (app.getStatus() != ApplicationStatus.APPROVED &&
                app.getStatus() != ApplicationStatus.IN_PROGRESS) {
            throw new IllegalStateException("Only approved or in-progress applications can be completed");
        }
        app.setStatus(ApplicationStatus.COMPLETED);
        return repo.save(app);
    }


}
