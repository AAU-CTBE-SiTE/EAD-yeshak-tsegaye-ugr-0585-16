package com.site.spring_ai_lab.controller;

import com.site.spring_ai_lab.service.AiChatService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiChatController {

    private final AiChatService aiChatService;

    // Constructor injection
    public AiChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    // Submit a question to the AI model
    @PostMapping("/chat")
    public ChatResponse chat(
            @Valid @RequestBody ChatRequest request) {

        String answer = aiChatService.ask(request.question());

        return new ChatResponse(request.question(), answer);
    }

    // Request DTO
    public record ChatRequest(
            @NotBlank(message = "Question must not be blank")
            String question) {
    }

    // Response DTO
    public record ChatResponse(
            String question,
            String answer) {
    }
}