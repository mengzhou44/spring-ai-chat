package com.example.geminidemo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private static final String CHAT_MEMORY_CONVERSATION_ID_KEY = "chat_memory_conversation_id";

    private final ChatClient chatClient;
    private final MessageChatMemoryAdvisor chatMemoryAdvisor;

    public GeminiService(ChatClient chatClient, ChatMemory chatMemory) {
        this.chatClient = chatClient;
        this.chatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
    }

    public String ask(String sessionId, String prompt) {
        if (prompt == null || prompt.isBlank()) {
            throw new IllegalArgumentException("prompt must not be blank");
        }
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("sessionId must not be blank");
        }
        return chatClient.prompt()
                .advisors(advisorSpec -> advisorSpec
                        .advisors(chatMemoryAdvisor)
                        .param(CHAT_MEMORY_CONVERSATION_ID_KEY, sessionId))
                .user(prompt)
                .call()
                .content();
    }
}
