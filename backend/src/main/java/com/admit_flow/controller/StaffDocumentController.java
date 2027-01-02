package com.admit_flow.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admit_flow.entity.Document;
import com.admit_flow.service.DocumentService;

@RestController
@RequestMapping("/api/staff/documents/{documentId}")
public class StaffDocumentController {

    private final DocumentService documentService;

    public StaffDocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PatchMapping("/verify")
    public Map<String, Object> verify(@PathVariable Long documentId) {
        return toMap(documentService.verify(documentId));
    }

    @PatchMapping("/reject")
    public Map<String, Object> reject(@PathVariable Long documentId,
                                      @RequestBody Map<String, String> body) {
        return toMap(documentService.reject(documentId, body.get("reason")));
    }

    private Map<String, Object> toMap(Document d) {
        return Map.of(
                "id", d.getId(),
                "docType", d.getDocType(),
                "status", d.getStatus(),
                "rejectionReason", d.getRejectionReason() == null ? "" : d.getRejectionReason());
    }
}