package demo.ktdh.controller;

import demo.ktdh.service.KnowledgeService;
import demo.ktdh.service.RagService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/knowledge")
@RequiredArgsConstructor
public class KnowledgeController {
    private final KnowledgeService knowledgeService;
    private final RagService ragService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(@RequestParam("file") MultipartFile file) throws Exception {
        return "Ingested documents: " + knowledgeService.ingest(file);
    }

    @GetMapping("/search")
    public List<Document> search(@RequestParam String query) {
        return ragService.search(query);
    }
}
