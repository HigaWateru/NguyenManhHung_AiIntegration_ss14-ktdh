package demo.ktdh.repository;

import demo.ktdh.entity.KnowledgeDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KnowledgeDocumentRepository extends JpaRepository<KnowledgeDocument, Long> {
    boolean existsBySourceAndContentHash(String source, String contentHash);
}
