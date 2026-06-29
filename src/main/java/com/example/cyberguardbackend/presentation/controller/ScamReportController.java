package com.example.cyberguardbackend.presentation.controller;

import com.example.cyberguardbackend.application.dto.ScamReportRequest;
import com.example.cyberguardbackend.application.dto.ScamReportResponse;
import com.example.cyberguardbackend.application.usecase.CreateScamReportUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ScamReportController {

    private final CreateScamReportUseCase createScamReportUseCase;

    @PostMapping
    public ResponseEntity<ScamReportResponse> submitReport(@RequestBody ScamReportRequest request) {
        ScamReportResponse response = createScamReportUseCase.execute(request);
        return ResponseEntity.ok(response);
    }
}
