# Migration Guide: LangChain4j -> Spring AI

This project was migrated from a LangChain4j-based Gemini setup to a Spring AI-based Google GenAI setup while keeping the REST contract unchanged.

## Scope

- Keep endpoint and DTO contract stable:
  - `POST /api/chat`
  - Request: `{"sessionId":"...", "prompt":"..."}`
  - Response: `{"answer":"..."}`
- Replace the AI integration layer with Spring AI primitives.
- Preserve per-session conversation continuity.

## Current State

- Spring Boot is using Spring AI 1.1.8.
- The dependency is:
  - `org.springframework.ai:spring-ai-starter-model-google-genai`
- The app uses the Google GenAI/Gemini API via:
  - `spring.ai.google.genai.api-key=${GEMINI_API_KEY:}`
- Conversation memory is implemented with Spring AI `ChatMemory` + `MessageChatMemoryAdvisor`.

## Key Migration Changes

### 1) Maven dependency update

The project moved from the LangChain4j Gemini dependency to the Spring AI Google GenAI model starter.

### 2) Config namespace update

The old Vertex/GCP style was replaced with the Google GenAI properties:

```yaml
spring:
  ai:
    google:
      genai:
        api-key: ${GEMINI_API_KEY:}
        chat:
          options:
            model: gemini-3.6-flash
```

### 3) Remove LangChain4j assistant abstraction

The previous LangChain4j assistant pattern was removed. The app now uses a direct `ChatClient` built from the `ChatModel`.

### 4) Session memory is now Spring AI-native

The project keeps conversation history per `sessionId` using:

- `ChatMemoryRepository`
- `InMemoryChatMemoryRepository`
- `MessageWindowChatMemory`
- `MessageChatMemoryAdvisor`

### 5) Service layer simplified

The service still validates input but now calls the `ChatClient` directly with an advisor that attaches the relevant session memory.

## Operational Notes

- The app no longer requires a Google Cloud project ID.
- It requires a Gemini API key in the environment.
- The recommended local setup is:

```bash
cat > .env << 'EOF'
GEMINI_API_KEY=your_gemini_api_key_here
EOF
```

Then run:

```bash
mvn spring-boot:run
```

## Validation Checklist

- App starts successfully without Vertex configuration.
- `/api/chat` returns a valid answer for a prompt.
- Blank `prompt` still fails validation.
- Blank `sessionId` still fails validation.
- Same `sessionId` keeps prior context.
- Different `sessionId` values remain isolated.

## Final Notes

This migration keeps the external REST contract stable while moving the implementation to the supported Spring AI Google GenAI path.
