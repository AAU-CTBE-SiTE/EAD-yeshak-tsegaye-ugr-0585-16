package com.site.ai_service.controller;

import com.site.ai_service.service.AiQuestionService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AiQuestionControllerTest {
    private final AiQuestionService service = mock(AiQuestionService.class);
    private final AiQuestionController controller = new AiQuestionController(service);

    @Test void rejectsMissingAndBlankQuestions() {
        assertEquals(HttpStatus.BAD_REQUEST, controller.askQuestion(Map.of()).getStatusCode());
        assertEquals(HttpStatus.BAD_REQUEST, controller.askQuestion(Map.of("question", "  ")).getStatusCode());
        verifyNoInteractions(service);
    }

    @Test void rejectsQuestionLongerThan500Characters() {
        assertEquals(HttpStatus.BAD_REQUEST,
                controller.askQuestion(Map.of("question", "x".repeat(501))).getStatusCode());
        verifyNoInteractions(service);
    }

    @Test void returnsAnswerForValidQuestion() {
        when(service.answerQuestion("How many orders?")).thenReturn("There is 1 order.");
        ResponseEntity<Map<String, String>> result =
                controller.askQuestion(Map.of("question", "How many orders?"));
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("There is 1 order.", result.getBody().get("answer"));
        verify(service).answerQuestion("How many orders?");
    }
}
