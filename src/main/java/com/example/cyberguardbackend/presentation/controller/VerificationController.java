package com.example.cyberguardbackend.presentation.controller;

import com.example.cyberguardbackend.application.dto.CheckResultResponse;
import com.example.cyberguardbackend.application.usecase.CheckPhoneNumberUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/verify")
@RequiredArgsConstructor
public class VerificationController {

    private final CheckPhoneNumberUseCase checkPhoneNumberUseCase;

    @GetMapping
    public ResponseEntity<CheckResultResponse> verifyEntity(@RequestParam String value) {
        CheckResultResponse result = checkPhoneNumberUseCase.execute(value);
        return ResponseEntity.ok(result);
    }
}
