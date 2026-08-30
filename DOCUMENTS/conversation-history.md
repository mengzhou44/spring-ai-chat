# Conversation Memory Testing

## Overview
The application supports in-memory conversation history per session. Each conversation is identified by a `sessionId`, and all messages within that session are retained in memory (up to 20 recent messages).

## Test Scenario: Tell Name → Ask Name

### First Request — Tell the system your name
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"session1","prompt":"My name is Alice"}'
```

**Expected response:** Gemini acknowledges the name (for example, "Nice to meet you, Alice!").

### Second Request — Ask it to recall your name (same sessionId)
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"session1","prompt":"What is my name?"}'
```

**Expected response:** Gemini recalls that the name is Alice — proving the session memory is active.

### Third Request — New session, no memory
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"session2","prompt":"What is my name?"}'
```

**Expected response:** Gemini does not know the name because this is a new session with no prior context.

## How It Works

1. **Session Isolation:** Each unique `sessionId` uses a separate memory context.
2. **Spring AI Integration:** The app builds a `ChatClient` and attaches a `MessageChatMemoryAdvisor` to each request.
3. **Message Window:** `MessageWindowChatMemory` keeps the 20 most recent messages and prevents unbounded history growth.
4. **Full Conversation Context:** The advisor includes prior messages from the same session before the new prompt is sent to Gemini.

## Architecture

- **Controller**: receives `sessionId` and `prompt` from the request body
- **Service**: validates the input and calls the AI layer with the session-aware advisor
- **AI Layer**: a Spring AI `ChatClient` built in the config class
- **Config**: wires `ChatMemoryRepository`, `ChatMemory`, and the chat client
