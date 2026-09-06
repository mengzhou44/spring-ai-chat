package com.example.geminidemo.web;

import com.example.geminidemo.dto.PromptRequest;
import com.example.geminidemo.dto.PromptResponse;
import com.example.geminidemo.service.GeminiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    private final GeminiService geminiService;

    public ChatController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping
    public ResponseEntity<PromptResponse> chat(@RequestBody PromptRequest request) {
        log.info("Received chat request for sessionId={}, prompt={}", request.sessionId(), request.prompt());
        String answer = geminiService.ask(request.sessionId(), request.prompt());
        return ResponseEntity.ok(new PromptResponse(answer));
    }
}
