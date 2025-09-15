package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Document;
import com.NIRDA.Knowledge.Models.enums.DocumentType;
import com.NIRDA.Knowledge.Services.DocumentService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }


    @GetMapping
    public List<Document> getAll() {
        return service.getAll();
    }


    @GetMapping("/{id}")
    public Document getById(@PathVariable UUID id) {
        return service.getById(id);
    }


    @PostMapping("/upload")
    public ResponseEntity<Document> upload(
            @RequestParam("projectId") UUID projectId,
            @RequestParam("documentType") DocumentType type,
            @RequestParam("file") MultipartFile file,
            @RequestParam("uploaderId") UUID uploaderId
    ) {
        Document doc = service.upload(projectId, type, file, uploaderId);
        return ResponseEntity.ok(doc);
    }


    @GetMapping("/download/{id}")
    public ResponseEntity<FileSystemResource> download(@PathVariable UUID id) {
        Document doc = service.getById(id);
        File file = new File(doc.getFilePath());

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        FileSystemResource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }


    @PatchMapping("/{id}/approve")
    public ResponseEntity<Document> approve(
            @PathVariable UUID id,
            @RequestParam UUID reviewerId
    ) {
        Document doc = service.approve(id, reviewerId);
        return ResponseEntity.ok(doc);
    }


    @PatchMapping("/{id}/reject")
    public ResponseEntity<Document> reject(
            @PathVariable UUID id,
            @RequestParam UUID reviewerId
    ) {
        Document doc = service.reject(id, reviewerId);
        return ResponseEntity.ok(doc);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Document> update(@PathVariable UUID id, @RequestBody Document d) {
        Document updated = service.update(id, d);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
