package com.example.cyberguardbackend.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamCallResponse {
    private String callId;
    private String callerNumber;
    private int riskLevel;
    private String status;
    private String warningMessage;
    private boolean shouldBlock;
}
