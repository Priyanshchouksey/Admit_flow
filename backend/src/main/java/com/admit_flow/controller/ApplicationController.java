package com.admit_flow.controller;

import com.admit_flow.dto.ApplicationSubmitRequest;
import com.admit_flow.entity.Application;
import com.admit_flow.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> submit(
            @RequestBody ApplicationSubmitRequest request) {

        Application app = applicationService.submit(request);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("id", app.getId());
        body.put("applicationNo", app.getApplicationNo());
        body.put("applicantName", app.getApplicant().getFullName());
        body.put("declaredCategory", app.getDeclaredCategory());
        body.put("effectiveCategory", app.getEffectiveCategory());
        body.put("marksPct", app.getMarksPct());
        body.put("status", app.getStatus());
        body.put("submittedAt", app.getSubmittedAt().toString());

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }
}