package com.site.spring_ai_lab.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiChatService {

    private final ChatClient chatClient;

    // Constructor injection
    public AiChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    // Send a question to the Ollama model
    public String ask(String question) {
        return chatClient.prompt()
                .system("You are a helpful assistant. Give clear and concise answers.")
                .user(question)
                .call()
                .content();
    }
}