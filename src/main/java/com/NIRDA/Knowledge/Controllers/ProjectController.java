package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Project;
import com.NIRDA.Knowledge.Services.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
@Tag(name = "Projects", description = "CRUD for projects")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service) { this.service = service; }

    @Operation(summary = "List projects")
    @GetMapping public List<Project> getAll() { return service.getAll(); }

    @Operation(summary = "Get project by id")
    @GetMapping("/{id}") public Project getById(@Parameter(description = "Project ID", required = true) @PathVariable UUID id) { return service.getById(id); }

    @Operation(summary = "Create project",
            requestBody = @RequestBody(required = true,
                    content = @Content(schema = @Schema(implementation = Project.class))))
    @PostMapping public Project create(@org.springframework.web.bind.annotation.RequestBody Project p) { return service.create(p); }

    @Operation(summary = "Update project",
            requestBody = @RequestBody(required = true,
                    content = @Content(schema = @Schema(implementation = Project.class))))
    @PutMapping("/{id}") public Project update(@Parameter(description = "Project ID", required = true) @PathVariable UUID id, @org.springframework.web.bind.annotation.RequestBody Project p) { return service.update(id, p); }

    @Operation(summary = "Delete project")
    @DeleteMapping("/{id}") public void delete(@Parameter(description = "Project ID", required = true) @PathVariable UUID id) { service.delete(id); }

    @Operation(summary = "Start project")
    @PatchMapping("/{id}/start")
    public ResponseEntity<Project> start(@Parameter(description = "Project ID", required = true) @PathVariable UUID id) {
        return ResponseEntity.ok(service.start(id));
    }

    @Operation(summary = "Complete project")
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Project> complete(@Parameter(description = "Project ID", required = true) @PathVariable UUID id) {
        return ResponseEntity.ok(service.complete(id));
    }

    @Operation(summary = "Update project progress")
    @PatchMapping("/{id}/progress")
    public ResponseEntity<Project> updateProgress(
            @Parameter(description = "Project ID", required = true) @PathVariable UUID id,
            @Parameter(description = "Progress percentage (0-100)") @RequestParam double percent
    ) {
        return ResponseEntity.ok(service.updateProgress(id, percent));
    }
}
