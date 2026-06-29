package com.example.cyberguardbackend.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamCallRequest {
    private String callerNumber;
    private String receiverNumber;
    private LocalDateTime startTime;
}
