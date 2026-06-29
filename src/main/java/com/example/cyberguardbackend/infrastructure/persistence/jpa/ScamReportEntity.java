package com.example.cyberguardbackend.infrastructure.persistence.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "scam_reports")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamReportEntity {
    @Id
    private String id;
    
    private String reportedByUserId;
    
    private String targetValue;
    
    private String targetType;
    
    @Column(length = 2000)
    private String evidenceText;
    
    private String evidenceImageUrl;
    
    private String evidenceAudioUrl;
    
    private String status;
    
    private LocalDateTime reportedAt;
}
