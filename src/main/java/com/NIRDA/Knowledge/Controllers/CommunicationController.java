package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Communication;
import com.NIRDA.Knowledge.Services.CommunicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/communications")
public class CommunicationController {
    private final CommunicationService service;
    public CommunicationController(CommunicationService service) { this.service = service; }

    @GetMapping
    public List<Communication> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Communication getById(@PathVariable UUID id) { return service.getById(id); }
    @PostMapping
    public Communication create(@RequestBody Communication c) { return service.create(c); }
    @PutMapping("/{id}") public Communication update(@PathVariable UUID id, @RequestBody Communication c) { return service.update(id, c); }
    @DeleteMapping("/{id}") public void delete(@PathVariable UUID id) { service.delete(id); }
    @PatchMapping("/{id}/read")
    public ResponseEntity<Communication> markAsRead(@PathVariable UUID id) {
        return ResponseEntity.ok(service.markAsRead(id));
    }
}
