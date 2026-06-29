package com.example.cyberguardbackend.infrastructure.messaging;

import com.example.cyberguardbackend.application.dto.ScamReportRequest;
import com.example.cyberguardbackend.infrastructure.config.KafkaConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaReportConsumer {

    @KafkaListener(topics = KafkaConfig.SCAM_REPORTS_TOPIC, groupId = "cyberguard-report-group")
    public void consumeScamReport(ScamReportRequest reportRequest) {
        log.info("Nhận báo cáo lừa đảo từ Kafka Topic: {}", reportRequest);
        // TODO: Gọi AI Service để phân tích ngữ cảnh / OCR hình ảnh
        // TODO: Cập nhật quan hệ vào Neo4j Graph DB
    }
}
