package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Milestone;
import com.NIRDA.Knowledge.Models.enums.MilestoneStatus;
import com.NIRDA.Knowledge.Respository.MilestoneRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class MilestoneService {
    private final MilestoneRepository repo;
    public MilestoneService(MilestoneRepository repo) { this.repo = repo; }

    public List<Milestone> getAll() { return repo.findAll(); }
    public Milestone getById(UUID id) { return repo.findById(id).orElseThrow(); }
    public Milestone create(Milestone m) { return repo.save(m); }
    public Milestone update(UUID id, Milestone m) {
        Milestone milestone = getById(id);
        milestone.setMilestoneName(m.getMilestoneName());
        milestone.setDescription(m.getDescription());
        milestone.setDueDate(m.getDueDate());
        milestone.setCompletionDate(m.getCompletionDate());
        milestone.setStatus(m.getStatus());
        return repo.save(milestone);
    }
    public void delete(UUID id) { repo.deleteById(id); }
    public Milestone start(UUID id) {
        Milestone milestone = getById(id);
        milestone.setStatus(MilestoneStatus.IN_PROGRESS);
        return repo.save(milestone);
    }

    public Milestone complete(UUID id) {
        Milestone milestone = getById(id);
        milestone.setStatus(MilestoneStatus.COMPLETED);
        milestone.setCompletionDate(LocalDate.now());
        return repo.save(milestone);
    }
}
