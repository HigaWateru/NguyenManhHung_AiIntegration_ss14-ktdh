package demo.ktdh.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "knowledge_documents", uniqueConstraints = @UniqueConstraint(name = "uk_knowledge_source_hash", columnNames = {
        "source", "content_hash" }))
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KnowledgeDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String source;
    @Column(name = "content_hash", nullable = false, length = 64)
    private String contentHash;
}
