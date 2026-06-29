package com.example.cyberguardbackend.infrastructure.persistence.neo4j;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpringDataNeo4jScamEntityRepository extends Neo4jRepository<ScamEntityNode, String> {

    Optional<ScamEntityNode> findByValue(String value);

    // Truy vấn Cypher tìm đường đi ngắn nhất giữa 2 thực thể lừa đảo
    @Query("MATCH (start:ScamEntity {value: $startValue}), (end:ScamEntity {value: $endValue}) " +
           "MATCH p = shortestPath((start)-[:LINKED_TO*..5]-(end)) " +
           "RETURN [n IN nodes(p) | n.value] AS path")
    List<String> findShortestPath(String startValue, String endValue);

    // Tính toán độ rủi ro lan truyền (network risk score) dựa trên các node lân cận trong bán kính 3 bước nhảy (hops)
    @Query("MATCH (e:ScamEntity {value: $value}) " +
           "OPTIONAL MATCH (e)-[:LINKED_TO*1..3]-(neighbor:ScamEntity) " +
           "WHERE neighbor.riskScore > 50 " +
           "RETURN coalesce(max(neighbor.riskScore) - count(neighbor) * 2, 0) as networkRisk")
    Integer calculateNetworkRisk(String value);

    // Thêm quan hệ LINKED_TO giữa hai nút trong đồ thị lừa đảo
    @Query("MATCH (a:ScamEntity {value: $sourceValue}), (b:ScamEntity {value: $targetValue}) " +
           "MERGE (a)-[r:LINKED_TO]->(b) " +
           "RETURN count(r)")
    void addRelationship(String sourceValue, String targetValue);
}
