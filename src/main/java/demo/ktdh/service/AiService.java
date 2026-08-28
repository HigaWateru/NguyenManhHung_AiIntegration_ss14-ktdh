package demo.ktdh.service;

import demo.ktdh.dto.ai.ChatResponse;
import demo.ktdh.tool.ProductTool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor @Slf4j
public class AiService {
    private final ChatClient.Builder chatClientBuilder;
    private final RagService ragService;
    private final ProductTool productTool;

    public ChatResponse chat(String message) {
        log.info("AI request received");
        String context = ragService.context(message);
        String answer = chatClientBuilder.build().prompt()
                .system("You are BloomGift's assistant. Answer in the user's language.\nUse the INTERNAL KNOWLEDGE only for care, policy, and wrapping questions; if it lacks the answer, say so. Never use internal knowledge for inventory. For stock or availability, call checkInventory. For mixed questions, use both the internal knowledge and the tool. Do not invent stock numbers.\n\nINTERNAL KNOWLEDGE:\n" + context)
                .user(message)
                .tools(productTool)
                .call().content();
        return new ChatResponse(answer);
    }
}
