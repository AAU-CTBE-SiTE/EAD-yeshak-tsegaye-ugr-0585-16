package com.site.spring_ai_lab.controller;

import com.site.spring_ai_lab.service.AiChatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AiChatControllerTest {

    private MockMvc mockMvc;
    private AiChatService aiChatService;

    @BeforeEach
    void setUp() {

        aiChatService = mock(AiChatService.class);

        mockMvc = MockMvcBuilders
                .standaloneSetup(new AiChatController(aiChatService))
                .build();
    }

    @Test
    void shouldReturnAnswerForValidQuestion() throws Exception {

        when(aiChatService.ask("What is Spring AI?"))
                .thenReturn("Spring AI integrates AI models.");

        mockMvc.perform(post("/api/ai/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "question": "What is Spring AI?"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.question")
                        .value("What is Spring AI?"))
                .andExpect(jsonPath("$.answer")
                        .value("Spring AI integrates AI models."));

        verify(aiChatService).ask("What is Spring AI?");
    }

    @Test
    void shouldRejectBlankQuestion() throws Exception {

        mockMvc.perform(post("/api/ai/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "question": ""
                                }
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(aiChatService);
    }

    @Test
    void shouldRejectMissingQuestion() throws Exception {

        mockMvc.perform(post("/api/ai/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(aiChatService);
    }
}