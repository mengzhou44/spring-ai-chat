# Chat (Spring Boot + Spring AI + Google GenAI)

A minimal Java Spring Boot project that accepts a user prompt and returns a Gemini response through Spring AI using the Google GenAI API.

## Prerequisites

- Java 17+
- Maven 3.9+
- Gemini API key from Google AI Studio

## Configure Environment (.env)

```bash
cat > .env << 'EOF'
GEMINI_API_KEY=your_gemini_api_key
EOF
```

The app loads `.env` automatically via Spring config import in `application.yaml`.

## Run

```bash
mvn spring-boot:run
```

## Test Endpoint

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"u1","prompt":"What is capital of China?"}'
```

Example response:

```json
{"answer":"The capital of China is Beijing."}
```
