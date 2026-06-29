package com.example.cyberguardbackend.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckResultResponse {
    private String value;
    private int riskScore;
    private RiskLevel riskLevel;
    private int reportCount;
    private String details;

    public enum RiskLevel {
        SAFE,
        SUSPICIOUS,
        DANGEROUS
    }
}
