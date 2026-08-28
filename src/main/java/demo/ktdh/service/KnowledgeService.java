package demo.ktdh.service;

import demo.ktdh.entity.KnowledgeDocument;
import demo.ktdh.repository.KnowledgeDocumentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

@Service @RequiredArgsConstructor @Slf4j
public class KnowledgeService {
    private final VectorStore vectorStore;
    private final KnowledgeDocumentRepository repository;

    @Transactional
    public int ingest(MultipartFile file) throws Exception {
        if (file.isEmpty()) throw new IllegalArgumentException("Uploaded file must not be empty");
        String source = Objects.requireNonNullElse(file.getOriginalFilename(), "uploaded-document");
        log.info("Starting knowledge ingestion for '{}'", source);
        List<Document> parsedDocuments = new TikaDocumentReader(file.getResource()).get();
        log.info("Tika parsed '{}' into {} document(s)", source, parsedDocuments.size());
        String text = parsedDocuments.stream().map(Document::getText).filter(Objects::nonNull).reduce("", (left, right) -> left + "\n" + right);
        if (text.isBlank()) throw new IllegalArgumentException("Tika could not extract text from: " + source);
        String hash = hash(text);
        if (repository.existsBySourceAndContentHash(source, hash)) return 0;
        Map<String, Object> metadata = Map.of("source", source, "category", category(source), "documentType", "uploaded-document", "contentHash", hash);
        log.info("Embedding and storing '{}' in PGVector", source);
        vectorStore.add(new TokenTextSplitter().apply(List.of(new Document(text, metadata))));
        repository.save(KnowledgeDocument.builder().source(source).contentHash(hash).build());
        log.info("Ingested uploaded document '{}'", source);
        return 1;
    }

    private String category(String source) { return source.startsWith("hoa-") ? "flower-care" : source.startsWith("doi-") ? "return-policy" : "gift-wrapping"; }
    private String hash(String text) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8))); }

}
