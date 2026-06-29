package com.example.cyberguardbackend.infrastructure.persistence.neo4j;

import com.example.cyberguardbackend.domain.model.ScamEntity;
import com.example.cyberguardbackend.domain.repository.ScamEntityGraphRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class Neo4jScamEntityGraphRepositoryImpl implements ScamEntityGraphRepository {

    private final SpringDataNeo4jScamEntityRepository neo4jRepository;

    @Override
    public ScamEntity save(ScamEntity entity) {
        ScamEntityNode node = toNode(entity);
        ScamEntityNode savedNode = neo4jRepository.save(node);
        return toDomain(savedNode);
    }

    @Override
    public Optional<ScamEntity> findByValue(String value) {
        return neo4jRepository.findByValue(value).map(this::toDomain);
    }

    @Override
    public void addRelationship(String sourceValue, String targetValue, String relationshipType) {
        // relationshipType có thể mở rộng thêm các loại quan hệ khác nhau
        neo4jRepository.addRelationship(sourceValue, targetValue);
    }

    @Override
    public List<String> findShortestPath(String startValue, String endValue) {
        return neo4jRepository.findShortestPath(startValue, endValue);
    }

    @Override
    public int calculateNetworkRisk(String entityValue) {
        Integer networkRisk = neo4jRepository.calculateNetworkRisk(entityValue);
        return networkRisk != null ? networkRisk : 0;
    }

    // Mapper helper methods
    private ScamEntityNode toNode(ScamEntity domain) {
        return ScamEntityNode.builder()
                .value(domain.getValue())
                .type(domain.getType().name())
                .riskScore(domain.getRiskScore())
                .reportCount(domain.getReportCount())
                .build();
    }

    private ScamEntity toDomain(ScamEntityNode node) {
        return ScamEntity.builder()
                .id(node.getValue()) // sử dụng value làm ID cho thực thể
                .value(node.getValue())
                .type(ScamEntity.EntityType.valueOf(node.getType()))
                .riskScore(node.getRiskScore())
                .reportCount(node.getReportCount())
                .lastReportedAt(LocalDateTime.now()) // Giá trị mặc định
                .build();
    }
}
