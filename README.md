# Chat-RAG (Spring Boot + Spring AI + Gemini + In-Memory Vector Store)

This is a cloned version of the original `chat` app with Retrieval-Augmented Generation (RAG) added.

What is included:

- Chat memory (multi-turn conversation context)
- In-memory vector database (`SimpleVectorStore`)
- PDF knowledge-base ingestion on app startup
- Embedding + indexing at startup
- Retrieval advisor automatically added to chat calls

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

## Knowledge Base PDF

Default location:

- `src/main/resources/knowledge-base/knowledge-base.pdf`

The app reads this PDF at startup and indexes it into an in-memory vector store.

If you want a different location, set this in `application.yaml`:

```yaml
app:
  rag:
    enabled: true
    knowledge-base: classpath:knowledge-base/knowledge-base.pdf
```

You can also point to a local file path, for example:

```yaml
app:
  rag:
    knowledge-base: file:/absolute/path/to/your/file.pdf
```

### Included Sample PDF (about 60 pages)

The project already includes a generated PDF at:

- `src/main/resources/knowledge-base/knowledge-base.pdf`

This file is license-safe for local testing and is in your requested 50-100 page range.

## Run

```bash
mvn spring-boot:run
```

On startup, logs will show the number of pages/chunks indexed.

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
