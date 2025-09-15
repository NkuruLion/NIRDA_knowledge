package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Milestone;
import com.NIRDA.Knowledge.Services.MilestoneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/milestones")
public class MilestoneController {
    private final MilestoneService service;
    public MilestoneController(MilestoneService service) { this.service = service; }

    @GetMapping
    public List<Milestone> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Milestone getById(@PathVariable UUID id) { return service.getById(id); }
    @PostMapping
    public Milestone create(@RequestBody Milestone m) { return service.create(m); }
    @PutMapping("/{id}") public Milestone update(@PathVariable UUID id, @RequestBody Milestone m) { return service.update(id, m); }
    @DeleteMapping("/{id}") public void delete(@PathVariable UUID id) { service.delete(id); }

    @PatchMapping("/{id}/start")
    public ResponseEntity<Milestone> start(@PathVariable UUID id) {
        return ResponseEntity.ok(service.start(id));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Milestone> complete(@PathVariable UUID id) {
        return ResponseEntity.ok(service.complete(id));
    }
}
