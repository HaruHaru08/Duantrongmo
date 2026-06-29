package com.example.cyberguardbackend.application.usecase;

import com.example.cyberguardbackend.application.dto.CheckResultResponse;
import com.example.cyberguardbackend.domain.model.ScamEntity;
import com.example.cyberguardbackend.domain.repository.ScamEntityGraphRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CheckPhoneNumberUseCase {

    private final ScamEntityGraphRepository graphRepository;

    public CheckResultResponse execute(String value) {
        // 1. Check if entity exists in Graph database
        Optional<ScamEntity> entityOpt = graphRepository.findByValue(value);

        if (entityOpt.isEmpty()) {
            return CheckResultResponse.builder()
                    .value(value)
                    .riskScore(0)
                    .riskLevel(CheckResultResponse.RiskLevel.SAFE)
                    .reportCount(0)
                    .details("Số điện thoại / URL chưa có trong cơ sở dữ liệu rủi ro.")
                    .build();
        }

        ScamEntity entity = entityOpt.get();

        // 2. Perform graph network risk score computation
        int networkRiskScore = graphRepository.calculateNetworkRisk(value);
        int finalRiskScore = Math.max(entity.getRiskScore(), networkRiskScore);

        // 3. Determine Risk Level
        CheckResultResponse.RiskLevel level = CheckResultResponse.RiskLevel.SAFE;
        String details = "Số điện thoại / URL an toàn.";

        if (finalRiskScore >= 75) {
            level = CheckResultResponse.RiskLevel.DANGEROUS;
            details = "CẢNH BÁO NGUY HIỂM: Thực thể này có điểm rủi ro rất cao và liên đới tới mạng lưới lừa đảo!";
        } else if (finalRiskScore >= 35) {
            level = CheckResultResponse.RiskLevel.SUSPICIOUS;
            details = "CẢNH BÁO NGHI NGỜ: Thực thể này từng bị báo cáo hoặc có quan hệ gián tiếp với tài khoản rủi ro.";
        }

        return CheckResultResponse.builder()
                .value(entity.getValue())
                .riskScore(finalRiskScore)
                .riskLevel(level)
                .reportCount(entity.getReportCount())
                .details(details)
                .build();
    }
}
