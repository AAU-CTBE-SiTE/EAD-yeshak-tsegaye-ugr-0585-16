package com.site.spring_ai_lab.service;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AiChatServiceTest {

    @Test
    void shouldReturnGeneratedAnswer() {

        ChatClient.Builder builder =
                mock(ChatClient.Builder.class);

        ChatClient chatClient =
                mock(ChatClient.class, RETURNS_DEEP_STUBS);

        when(builder.build()).thenReturn(chatClient);

        String question = "What is Spring AI?";
        String expectedAnswer = "Spring AI integrates AI models.";

        when(chatClient.prompt()
                .system("You are a helpful assistant. Give clear and concise answers.")
                .user(question)
                .call()
                .content())
                .thenReturn(expectedAnswer);

        // Clear recorded mock setup invocations
        clearInvocations(chatClient);

        AiChatService service = new AiChatService(builder);

        String answer = service.ask(question);

        assertEquals(expectedAnswer, answer);

        verify(builder).build();
        verify(chatClient).prompt();
    }
}