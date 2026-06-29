package com.example.cyberguardbackend.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SpringDataJpaScamReportRepository extends JpaRepository<ScamReportEntity, String> {
    List<ScamReportEntity> findByTargetValue(String targetValue);
}
