package com.example.cyberguardbackend.domain.repository;

import com.example.cyberguardbackend.domain.model.ScamEntity;
import java.util.List;
import java.util.Optional;

public interface ScamEntityGraphRepository {
    ScamEntity save(ScamEntity entity);
    Optional<ScamEntity> findByValue(String value);
    void addRelationship(String sourceValue, String targetValue, String relationshipType);
    List<String> findShortestPath(String startValue, String endValue);
    int calculateNetworkRisk(String entityValue);
}
