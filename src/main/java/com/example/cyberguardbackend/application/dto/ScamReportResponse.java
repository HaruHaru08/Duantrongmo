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
public class ScamReportResponse {
    private String id;               // ID duy nhất của báo cáo được hệ thống sinh ra
    private String reportedByUserId; // ID người báo cáo
    private String targetValue;      // Số điện thoại, liên kết URL hoặc tài khoản ngân hàng bị báo cáo
    private String targetType;       // Loại đối tượng (PHONE, BANK_ACCOUNT, URL)
    private String status;           // Trạng thái (PENDING, APPROVED, REJECTED)
    private LocalDateTime reportedAt;// Ngày giờ tiếp nhận báo cáo
}
