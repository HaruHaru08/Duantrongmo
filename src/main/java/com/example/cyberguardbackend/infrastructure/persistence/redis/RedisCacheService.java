package com.example.cyberguardbackend.infrastructure.persistence.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RedisCacheService {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String CACHE_PREFIX = "scam:entity:";

    public void cacheScamScore(String value, int riskScore, int ttlHours) {
        String key = CACHE_PREFIX + value;
        redisTemplate.opsForValue().set(key, riskScore, Duration.ofHours(ttlHours));
    }

    public Integer getCachedScamScore(String value) {
        String key = CACHE_PREFIX + value;
        Object cachedValue = redisTemplate.opsForValue().get(key);
        return cachedValue != null ? (Integer) cachedValue : null;
    }

    public void evict(String value) {
        String key = CACHE_PREFIX + value;
        redisTemplate.delete(key);
    }
}
