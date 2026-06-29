package com.example.cyberguardbackend.application.usecase;

import com.example.cyberguardbackend.application.dto.ScamReportRequest;
import com.example.cyberguardbackend.application.dto.ScamReportResponse;
import com.example.cyberguardbackend.domain.model.ScamReport;
import com.example.cyberguardbackend.domain.repository.ScamReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateScamReportUseCase {

    private final ScamReportRepository reportRepository;

    public ScamReportResponse execute(ScamReportRequest request) {
        // Build Domain model
        ScamReport report = ScamReport.builder()
                .id(UUID.randomUUID().toString())
                .reportedByUserId(request.getReportedByUserId())
                .targetValue(request.getTargetValue())
                .targetType(ScamReport.TargetType.valueOf(request.getTargetType().toUpperCase()))
                .evidenceText(request.getEvidenceText())
                .evidenceImageUrl(request.getEvidenceImageUrl())
                .evidenceAudioUrl(request.getEvidenceAudioUrl())
                .status(ScamReport.ReportStatus.PENDING)
                .reportedAt(LocalDateTime.now())
                .build();

        // Save using Domain Repository interface
        ScamReport savedReport = reportRepository.save(report);

        // TODO: Publish event to Kafka for async processing (updating Graph DB, running heavy AI models)
        
        // Return response DTO
        return ScamReportResponse.builder()
                .id(savedReport.getId())
                .reportedByUserId(savedReport.getReportedByUserId())
                .targetValue(savedReport.getTargetValue())
                .targetType(savedReport.getTargetType().name())
                .status(savedReport.getStatus().name())
                .reportedAt(savedReport.getReportedAt())
                .build();
    }
}
