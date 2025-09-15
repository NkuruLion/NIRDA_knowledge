package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Resource;
import com.NIRDA.Knowledge.Services.ResourceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {
    private final ResourceService service;
    public ResourceController(ResourceService service) { this.service = service; }

    @GetMapping
    public List<Resource> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Resource getById(@PathVariable UUID id) { return service.getById(id); }
    @PostMapping
    public Resource create(@RequestBody Resource r) { return service.create(r); }
    @PutMapping("/{id}") public Resource update(@PathVariable UUID id, @RequestBody Resource r) { return service.update(id, r); }
    @DeleteMapping("/{id}") public void delete(@PathVariable UUID id) { service.delete(id); }

    @PatchMapping("/{id}/allocate")
    public ResponseEntity<Resource> allocate(@PathVariable UUID id, @RequestParam UUID projectId) {
        return ResponseEntity.ok(service.allocate(id, projectId));
    }

    @PatchMapping("/{id}/release")
    public ResponseEntity<Resource> release(@PathVariable UUID id) {
        return ResponseEntity.ok(service.release(id));
    }
}
