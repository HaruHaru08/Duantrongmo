package com.example.cyberguardbackend.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamReportRequest {
    private String reportedByUserId; // ID của người dùng thực hiện báo cáo
    private String targetValue;      // Số điện thoại, liên kết URL hoặc tài khoản ngân hàng bị báo cáo
    private String targetType;       // Loại đối tượng (PHONE, BANK_ACCOUNT, URL)
    private String evidenceText;     // Bằng chứng văn bản
    private String evidenceImageUrl; // Đường dẫn ảnh chụp màn hình bằng chứng
    private String evidenceAudioUrl; // Đường dẫn file âm thanh ghi âm cuộc gọi
}
