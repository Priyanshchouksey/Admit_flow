package com.admit_flow.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.admit_flow.entity.Document;
import com.admit_flow.service.DocumentService;

@CrossOrigin(origins = "http://localhost:5173")

@RestController
@RequestMapping("/api/applications/{applicationId}/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> upload(@PathVariable Long applicationId,
                                      @RequestParam String docType,
                                      @RequestParam MultipartFile file) {
        return toMap(documentService.upload(applicationId, docType, file));
    }

    @GetMapping
    public List<Map<String, Object>> list(@PathVariable Long applicationId) {
        return documentService.list(applicationId).stream()
                .map(this::toMap)
                .toList();
    }

    private Map<String, Object> toMap(Document d) {
        return Map.of(
                "id", d.getId(),
                "docType", d.getDocType(),
                "originalName", d.getOriginalName(),
                "status", d.getStatus(),
                "rejectionReason", d.getRejectionReason() == null ? "" : d.getRejectionReason(),
                "uploadedAt", String.valueOf(d.getUploadedAt()));
    }
}