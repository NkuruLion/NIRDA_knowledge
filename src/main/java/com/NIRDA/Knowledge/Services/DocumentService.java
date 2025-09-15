package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Document;
import com.NIRDA.Knowledge.Models.Project;
import com.NIRDA.Knowledge.Models.User;
import com.NIRDA.Knowledge.Models.enums.DocumentStatus;
import com.NIRDA.Knowledge.Models.enums.DocumentType;
import com.NIRDA.Knowledge.Respository.DocumentRepository;
import com.NIRDA.Knowledge.Respository.ProjectRepository;
import com.NIRDA.Knowledge.Respository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final DocumentRepository repo;
    private final ProjectRepository projectRepo;
    private final UserRepository userRepo;

    public DocumentService(DocumentRepository repo, ProjectRepository projectRepo, UserRepository userRepo) {
        this.repo = repo;
        this.projectRepo = projectRepo;
        this.userRepo = userRepo;
    }

    public List<Document> getAll() {
        return repo.findAll();
    }

    public Document getById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Document not found"));
    }


    public Document upload(UUID projectId, DocumentType type, MultipartFile file, UUID uploaderId) {
        try {

            Project project = projectRepo.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found"));


            String uploadDir = "uploads/documents/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();


            String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            String filePath = uploadDir + uniqueFileName;


            file.transferTo(new File(filePath));


            Document doc = new Document();
            doc.setProject(project);
            doc.setDocumentType(type);
            doc.setFileName(file.getOriginalFilename());
            doc.setFilePath(filePath);
            doc.setUploadDate(LocalDate.from(LocalDateTime.now()));
            doc.setStatus(DocumentStatus.PENDING);

            return repo.save(doc);

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file: " + e.getMessage(), e);
        }
    }

    public Document update(UUID id, Document d) {
        Document doc = getById(id);
        doc.setDocumentType(d.getDocumentType());
        doc.setFileName(d.getFileName());
        doc.setFilePath(d.getFilePath());
        doc.setStatus(d.getStatus());
        return repo.save(doc);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }

    public Document approve(UUID id, UUID reviewerId) {
        Document doc = getById(id);
        User reviewer = userRepo.findById(reviewerId)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        doc.setStatus(DocumentStatus.APPROVED);
        doc.setReviewedBy(reviewer);
        return repo.save(doc);
    }

    public Document reject(UUID id, UUID reviewerId) {
        Document doc = getById(id);
        User reviewer = userRepo.findById(reviewerId)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        doc.setStatus(DocumentStatus.REJECTED);
        doc.setReviewedBy(reviewer);
        return repo.save(doc);
    }
}
