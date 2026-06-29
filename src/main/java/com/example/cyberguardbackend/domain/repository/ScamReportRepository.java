package com.example.cyberguardbackend.domain.repository;

import com.example.cyberguardbackend.domain.model.ScamReport;
import java.util.List;
import java.util.Optional;

public interface ScamReportRepository {
    ScamReport save(ScamReport report);
    Optional<ScamReport> findById(String id);
    List<ScamReport> findByTargetValue(String targetValue);
    List<ScamReport> findAll();
}
