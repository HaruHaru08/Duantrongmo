package com.example.cyberguardbackend.infrastructure.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    public static final String SCAM_REPORTS_TOPIC = "scam-reports-topic";
    public static final String ALERT_NOTIFICATIONS_TOPIC = "alert-notifications-topic";

    @Bean
    public NewTopic scamReportsTopic() {
        return TopicBuilder.name(SCAM_REPORTS_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic alertNotificationsTopic() {
        return TopicBuilder.name(ALERT_NOTIFICATIONS_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
