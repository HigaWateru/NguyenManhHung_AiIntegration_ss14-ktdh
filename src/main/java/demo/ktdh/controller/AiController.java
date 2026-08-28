package demo.ktdh.controller;

import demo.ktdh.dto.ai.ChatRequest;
import demo.ktdh.dto.ai.ChatResponse;
import demo.ktdh.service.AiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
public class AiController {
    private final AiService aiService;

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        return aiService.chat(request.message());
    }
}
