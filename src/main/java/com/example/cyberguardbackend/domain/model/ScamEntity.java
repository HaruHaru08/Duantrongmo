package com.example.cyberguardbackend.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamEntity {
    private String id;
    private String value;
    private EntityType type;
    private int riskScore;
    private int reportCount;
    private LocalDateTime lastReportedAt;

    public enum EntityType {
        PHONE,
        URL,
        BANK_ACCOUNT
    }
}
