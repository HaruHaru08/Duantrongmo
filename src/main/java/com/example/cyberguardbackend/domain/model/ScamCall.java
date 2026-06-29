package com.example.cyberguardbackend.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * ScamCall đại diện cho thông tin một cuộc gọi lạ xuất hiện trong hệ thống cần phân tích rủi ro.
 * Đây là một Domain Model thuần túy (POJO), không bị phụ thuộc vào các thư viện lưu trữ dữ liệu (JPA/Hibernate).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamCall {
    private String id;               // ID duy nhất của cuộc gọi
    private String callerNumber;     // Số điện thoại gọi đến (Số lạ cần quét)
    private String receiverNumber;   // Số điện thoại nhận (Thiết bị người dùng)
    private LocalDateTime startTime; // Thời gian cuộc gọi bắt đầu
    private LocalDateTime endTime;   // Thời gian cuộc gọi kết thúc
    private CallStatus status;       // Trạng thái xử lý (PENDING, ANALYZING, SAFE, SCAM)
    private int riskLevel;           // Mức độ rủi ro lừa đảo (Từ 0 đến 100)

    public enum CallStatus {
        PENDING,
        ANALYZING,
        SAFE,
        SCAM
    }
}
