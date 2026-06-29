package com.example.cyberguardbackend.infrastructure.persistence.neo4j;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashSet;
import java.util.Set;

@Node("ScamEntity")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScamEntityNode {
    @Id
    private String value; // Số điện thoại, URL, hoặc số tài khoản ngân hàng
    private String type;  // PHONE, URL, BANK_ACCOUNT
    private int riskScore;
    private int reportCount;

    @Relationship(type = "LINKED_TO")
    @Builder.Default
    private Set<ScamEntityNode> linkedEntities = new HashSet<>();
}
