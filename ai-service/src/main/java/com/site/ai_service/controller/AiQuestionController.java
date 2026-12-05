package com.site.ai_service.controller;

import com.site.ai_service.service.AiQuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiQuestionController {

    private final AiQuestionService aiQuestionService;

    public AiQuestionController(AiQuestionService aiQuestionService) {
        this.aiQuestionService = aiQuestionService;
    }

    @PostMapping("/ask")
    public ResponseEntity<Map<String, String>> askQuestion(@RequestBody Map<String, String> request) {
        String question = request == null ? null : request.get("question");
        if (question == null || question.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Question cannot be empty"));
        }
        if (question.length() > 500) {
            return ResponseEntity.badRequest().body(Map.of("error", "Question exceeds 500 characters"));
        }
        String answer = aiQuestionService.answerQuestion(question);
        return ResponseEntity.ok(Map.of("question", question, "answer", answer));
    }
}
