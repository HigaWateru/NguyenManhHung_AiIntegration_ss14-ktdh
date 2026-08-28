package demo.ktdh.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RagService {
    private final VectorStore vectorStore;

    public List<Document> search(String query) {
        List<Document> documents = vectorStore.similaritySearch(SearchRequest.builder().query(query).topK(5).build());
        log.info("RAG search query='{}', documents={}", query, documents.size());
        return documents;
    }

    public String context(String query) {
        return search(query).stream().map(Document::getText).filter(text -> text != null && !text.isBlank())
                .reduce((left, right) -> left + "\n\n" + right).orElse("No relevant internal document was found.");
    }
}
