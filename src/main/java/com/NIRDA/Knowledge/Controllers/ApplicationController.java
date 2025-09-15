package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Application;
import com.NIRDA.Knowledge.Services.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/applications")
@Tag(name = "Applications", description = "CRUD for applications")
public class ApplicationController {
    private final ApplicationService service;
    public ApplicationController(ApplicationService service) { this.service = service; }

    @Operation(summary = "List applications", description = "Returns all applications")
    @GetMapping
    public List<Application> getAll() { return service.getAll(); }
    @Operation(summary = "Get application by id")
    @GetMapping("/{id}")
    public Application getById(@Parameter(description = "Application ID", required = true) @PathVariable UUID id) { return service.getById(id); }
    @Operation(summary = "Create application",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(schema = @Schema(implementation = Application.class))
            ),
            responses = {@ApiResponse(responseCode = "200", description = "Created",
                    content = @Content(schema = @Schema(implementation = Application.class)))}
    )
    @PostMapping
    public Application create(@RequestBody Application a) { return service.create(a); }
    @Operation(summary = "Update application",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(schema = @Schema(implementation = Application.class))
            ))
    @PutMapping("/{id}")
    public Application update(@Parameter(description = "Application ID", required = true) @PathVariable UUID id, @RequestBody Application a) { return service.update(id, a); }
    @Operation(summary = "Delete application")
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "Application ID", required = true) @PathVariable UUID id) { service.delete(id); }


    @Operation(summary = "Approve application")
    @PatchMapping("/{id}/approve")
    public ResponseEntity<Application> approve (@Parameter(description = "Application ID", required = true) @PathVariable UUID id) {
        return ResponseEntity.ok(service.approve(id));
    }

    @Operation(summary = "Reject application")
    @PatchMapping("/{id}/reject")
    public ResponseEntity<Application> reject (@Parameter(description = "Application ID", required = true) @PathVariable UUID id) {
        return ResponseEntity.ok(service.reject(id));
    }

    @Operation(summary = "Complete application")
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Application> complete (@Parameter(description = "Application ID", required = true) @PathVariable UUID id) {
        return ResponseEntity.ok(service.complete(id));
    }



}
