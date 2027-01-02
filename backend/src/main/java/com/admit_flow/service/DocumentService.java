package com.admit_flow.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.admit_flow.entity.Application;
import com.admit_flow.entity.Document;
import com.admit_flow.exception.BadRequestException;
import com.admit_flow.exception.NotFoundException;
import com.admit_flow.repository.ApplicationRepository;
import com.admit_flow.repository.DocumentRepository;

@Service
public class DocumentService {

    private static final Set<String> ALLOWED =
            Set.of("application/pdf", "image/jpeg", "image/png");
    private static final long MAX_BYTES = 5L * 1024 * 1024;
    private static final Path UPLOAD_DIR = Paths.get("uploads");

    private final DocumentRepository documentRepository;
    private final ApplicationRepository applicationRepository;

    public DocumentService(DocumentRepository documentRepository,
                           ApplicationRepository applicationRepository) {
        this.documentRepository = documentRepository;
        this.applicationRepository = applicationRepository;
    }

    public Document upload(Long applicationId, String docType, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("File is required");
        }
        if (docType == null || docType.isBlank()) {
            throw new BadRequestException("docType is required");
        }
        if (!ALLOWED.contains(file.getContentType())) {
            throw new BadRequestException("Only PDF, JPG and PNG allowed");
        }
        if (file.getSize() > MAX_BYTES) {
            throw new BadRequestException("File must be under 5 MB");
        }

        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new NotFoundException("Application not found"));

        String storageKey = UUID.randomUUID() + "_" + file.getOriginalFilename();
        try {
            Files.createDirectories(UPLOAD_DIR);
            file.transferTo(UPLOAD_DIR.resolve(storageKey).toAbsolutePath());
        } catch (IOException e) {
            throw new BadRequestException("Could not save file");
        }

        Document doc = new Document();
        doc.setApplication(app);
        doc.setDocType(docType);
        doc.setStorageKey(storageKey);
        doc.setOriginalName(file.getOriginalFilename());
        doc.setContentType(file.getContentType());
        doc.setSizeBytes(file.getSize());
        doc.setStatus("PENDING");
        doc.setUploadedAt(LocalDateTime.now());
        return documentRepository.save(doc);
    }

    public List<Document> list(Long applicationId) {
        return documentRepository.findByApplicationId(applicationId);
    }
    public Document verify(Long documentId) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new NotFoundException("Document not found"));
        doc.setStatus("VERIFIED");
        doc.setRejectionReason(null);
        doc.setVerifiedAt(LocalDateTime.now());
        return documentRepository.save(doc);
    }

    public Document reject(Long documentId, String reason) {
        if (reason == null || reason.isBlank()) {
            throw new BadRequestException("Rejection reason is required");
        }
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new NotFoundException("Document not found"));
        doc.setStatus("REJECTED");
        doc.setRejectionReason(reason);
        doc.setVerifiedAt(LocalDateTime.now());
        return documentRepository.save(doc);
    }
}