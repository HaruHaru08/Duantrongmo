package com.example.cyberguardbackend.infrastructure.persistence.jpa;

import com.example.cyberguardbackend.domain.model.ScamReport;
import com.example.cyberguardbackend.domain.repository.ScamReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaScamReportRepositoryImpl implements ScamReportRepository {

    private final SpringDataJpaScamReportRepository jpaRepository;

    @Override
    public ScamReport save(ScamReport report) {
        ScamReportEntity entity = toEntity(report);
        ScamReportEntity savedEntity = jpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<ScamReport> findById(String id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<ScamReport> findByTargetValue(String targetValue) {
        return jpaRepository.findByTargetValue(targetValue).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScamReport> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    // Mapper helper methods
    private ScamReportEntity toEntity(ScamReport domain) {
        return ScamReportEntity.builder()
                .id(domain.getId())
                .reportedByUserId(domain.getReportedByUserId())
                .targetValue(domain.getTargetValue())
                .targetType(domain.getTargetType().name())
                .evidenceText(domain.getEvidenceText())
                .evidenceImageUrl(domain.getEvidenceImageUrl())
                .evidenceAudioUrl(domain.getEvidenceAudioUrl())
                .status(domain.getStatus().name())
                .reportedAt(domain.getReportedAt())
                .build();
    }

    private ScamReport toDomain(ScamReportEntity entity) {
        return ScamReport.builder()
                .id(entity.getId())
                .reportedByUserId(entity.getReportedByUserId())
                .targetValue(entity.getTargetValue())
                .targetType(ScamReport.TargetType.valueOf(entity.getTargetType()))
                .evidenceText(entity.getEvidenceText())
                .evidenceImageUrl(entity.getEvidenceImageUrl())
                .evidenceAudioUrl(entity.getEvidenceAudioUrl())
                .status(ScamReport.ReportStatus.valueOf(entity.getStatus()))
                .reportedAt(entity.getReportedAt())
                .build();
    }
}
