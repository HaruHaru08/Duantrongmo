package com.example.cyberguardbackend.infrastructure.ai;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PhishingDetectionClient {

    public boolean detectPhishingWebsite(String url) {
        log.info("Gửi URL '{}' tới AI Server để phân tích entropy, HTML DOM và logo giả mạo...", url);
        // Giả lập phân tích URL và logo giả mạo
        return url.contains("login") && url.contains("security-bank");
    }
}
