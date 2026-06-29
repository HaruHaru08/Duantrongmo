package com.example.cyberguardbackend.presentation.controller;

import com.example.cyberguardbackend.application.dto.ScamCallRequest;
import com.example.cyberguardbackend.application.dto.ScamCallResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * REST Controller cho Module 1: Real-time Call & SMS Screening.
 * Tiếp nhận thông tin cuộc gọi lạ từ Mobile App gửi về để đánh giá rủi ro tức thì.
 */
@RestController
@RequestMapping("/api/v1/calls")
@Slf4j
public class ScamCallController {

    @PostMapping("/screen")
    public ResponseEntity<ScamCallResponse> screenCall(@RequestBody ScamCallRequest request) {
        log.info("Nhận cuộc gọi lạ cần quét: Từ={} Đến={}", request.getCallerNumber(), request.getReceiverNumber());

        // Kiểm tra dữ liệu đầu vào cơ bản
        if (request.getCallerNumber() == null || request.getCallerNumber().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // Giả lập logic kiểm tra điểm rủi ro của hệ thống
        int mockRiskLevel = 0;
        String warningMessage = "Số điện thoại an toàn.";
        String status = "SAFE";
        boolean shouldBlock = false;

        // Giả lập phát hiện số điện thoại lừa đảo giả danh
        if (request.getCallerNumber().contains("0987654321") || request.getCallerNumber().contains("1900")) {
            mockRiskLevel = 85;
            warningMessage = "CẢNH BÁO NGUY HIỂM: Số điện thoại này nằm trong danh sách đen lừa đảo giả danh cơ quan pháp luật!";
            status = "SCAM";
            shouldBlock = true;
        } else if (request.getCallerNumber().startsWith("+84") && request.getCallerNumber().endsWith("444")) {
            mockRiskLevel = 50;
            warningMessage = "CẢNH BÁO NGHI NGỜ: Số điện thoại có dấu hiệu phát tán cuộc gọi rác quảng cáo.";
            status = "SUSPICIOUS";
            shouldBlock = false;
        }

        ScamCallResponse response = ScamCallResponse.builder()
                .callId(UUID.randomUUID().toString())
                .callerNumber(request.getCallerNumber())
                .riskLevel(mockRiskLevel)
                .status(status)
                .warningMessage(warningMessage)
                .shouldBlock(shouldBlock)
                .build();

        return ResponseEntity.ok(response);
    }
}
