package com.example.geminidemo.service;

import com.example.geminidemo.ai.tools.CalculatorTool;
import com.example.geminidemo.ai.tools.WeatherLookupTool;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private static final Logger log = LoggerFactory.getLogger(GeminiService.class);
    private static final String CHAT_MEMORY_CONVERSATION_ID_KEY = "chat_memory_conversation_id";

    private final ChatClient chatClient;
    private final MessageChatMemoryAdvisor chatMemoryAdvisor;
    private final QuestionAnswerAdvisor questionAnswerAdvisor;

    public GeminiService(ChatClient chatClient,
            ChatMemory chatMemory,
            VectorStore vectorStore) {
        this.chatClient = chatClient;
 
        this.chatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        this.questionAnswerAdvisor = QuestionAnswerAdvisor.builder(vectorStore).build();
    }

    public String ask(String sessionId, String prompt) {
        if (prompt == null || prompt.isBlank()) {
            throw new IllegalArgumentException("prompt must not be blank");
        }
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("sessionId must not be blank");
        }

        Instant start = Instant.now();
        boolean toolRequest = looksLikeToolRequest(prompt);
        log.info("=== REQUEST START === sessionId={}, prompt={}, toolRequest={}", sessionId, prompt, toolRequest);

        String result;
        if (toolRequest) {
            Instant toolPathStart = Instant.now();
            log.info("=== TOOL PATH === sessionId={}, prompt={}", sessionId, prompt);
            
            result = chatClient.prompt()
                    .system("You are a tool-calling assistant. For weather, temperature, forecast, and arithmetic requests, use the available tool and ignore resume or document context. Do not answer from the knowledge base for these requests. Return the tool result directly. For file system requests, use the filesystem tool if available.")
                    .user(prompt)
                    .call()
                    .content();
            log.info("=== TOOL PATH DONE === sessionId={}, elapsedMs={}", sessionId,
                    Duration.between(toolPathStart, Instant.now()).toMillis());
        }
        else {
            Instant ragPathStart = Instant.now();
            log.info("=== RAG PATH === sessionId={}, prompt={}", sessionId, prompt);
            result = chatClient.prompt()
                    .advisors(advisorSpec -> {
                        advisorSpec.advisors(chatMemoryAdvisor, questionAnswerAdvisor);
                        advisorSpec.param(CHAT_MEMORY_CONVERSATION_ID_KEY, sessionId);
                    })
                    .user(prompt)
                    .call()
                    .content();
            log.info("=== RAG PATH DONE === sessionId={}, elapsedMs={}", sessionId,
                    Duration.between(ragPathStart, Instant.now()).toMillis());
        }

        log.info("=== REQUEST END === sessionId={}, answerLength={}, totalElapsedMs={}", sessionId,
                result == null ? 0 : result.length(),
                Duration.between(start, Instant.now()).toMillis());
        return result;
    }

    private boolean looksLikeToolRequest(String prompt) {
        String lower = prompt.toLowerCase();
        boolean explicitWeather = lower.contains("weather")
                || lower.contains("temperature")
                || lower.contains("forecast")
                || lower.contains("rain")
                || lower.contains("sunny")
                || lower.contains("cloudy")
                || lower.contains("humidity");

        boolean explicitMath = lower.contains("calculate")
                || lower.contains("math")
                || lower.contains("compute")
                || lower.contains("evaluate")
                || lower.contains("what is") && (lower.contains("+") || lower.contains("-") || lower.contains("*") || lower.contains("/"));

        boolean explicitDocumentRead = lower.contains("read ")
                || lower.contains("open ")
                || lower.contains("show me ")
                || lower.contains("document")
                || lower.contains("file")
                || lower.contains("summary.md")
                || lower.contains("plan.md")
                || lower.contains("readme.md")
                || lower.contains(".md")
                || lower.contains(".txt");

        boolean numericEquation = lower.matches(".*\\d.*[+\\-*/].*\\d.*");

        return explicitWeather || explicitMath || explicitDocumentRead || numericEquation;
    }
}
