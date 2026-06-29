package com.example.cyberguardbackend.infrastructure.messaging;

import com.example.cyberguardbackend.infrastructure.config.KafkaConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaAlertProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendScamAlert(String value, String message) {
        log.info("Gửi cảnh báo rủi ro về Kafka cho: {}, Nội dung: {}", value, message);
        kafkaTemplate.send(KafkaConfig.ALERT_NOTIFICATIONS_TOPIC, value, message);
    }
}
