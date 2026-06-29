package com.example.cyberguardbackend.infrastructure.ai;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AudioAnalysisClient {

    public String transcribeAndAnalyzeScam(byte[] audioData) {
        log.info("Gửi dữ liệu âm thanh đến AI Inference Server để chạy PhoWhisper (STT) và PhoBERT (NLP)...");
        // Giả lập giao tiếp REST hoặc gRPC với FastAPI AI Server
        // Thực tế sẽ dùng WebClient để gọi API ngoại vi
        boolean isScamDetected = Math.random() > 0.5;
        return isScamDetected ? "SCAM_DETECTION: Giả danh công an đòi chuyển khoản ví điện tử" : "CLEAN";
    }
}
