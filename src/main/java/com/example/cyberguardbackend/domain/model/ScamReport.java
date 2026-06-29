package com.example.cyberguardbackend.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * ScamReport chứa thông tin báo cáo lừa đảo từ cộng đồng (Crowdsourcing).
 * Đây là một Domain Model thuần túy (POJO), không phụ thuộc vào bất kỳ framework ORM nào.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamReport {
    private String id;                 // ID duy nhất của báo cáo
    private String reportedByUserId;   // ID của người dùng báo cáo (nhóm cộng đồng)
    private String targetValue;        // Đối tượng bị báo cáo (Số điện thoại, số tài khoản ngân hàng hoặc liên kết URL)
    private TargetType targetType;     // Phân loại đối tượng (PHONE, BANK_ACCOUNT, URL)
    private String evidenceText;       // Bằng chứng dạng văn bản (Nội dung tin nhắn sao chép, đoạn hội thoại nhập tay)
    private String evidenceImageUrl;   // URL hình ảnh bằng chứng (Ảnh chụp màn hình tin nhắn, giao dịch lừa đảo)
    private String evidenceAudioUrl;   // URL tệp âm thanh ghi âm cuộc gọi lừa đảo
    private ReportStatus status;       // Trạng thái xử lý báo cáo (PENDING, APPROVED, REJECTED)
    private LocalDateTime reportedAt;  // Ngày giờ thực hiện báo cáo

    public enum TargetType {
        PHONE,
        BANK_ACCOUNT,
        URL
    }

    public enum ReportStatus {
        PENDING,
        APPROVED,
        REJECTED
    }
}
