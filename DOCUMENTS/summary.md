# Summary

This project is a Spring Boot + Spring AI + Gemini application extended with Retrieval-Augmented Generation (RAG).

## What it does

- Handles chat requests with Gemini
- Keeps conversation context in memory per session
- Loads a PDF knowledge base at application startup
- Splits the PDF into chunks
- Embeds those chunks with Spring AI
- Stores them in an in-memory vector database
- Retrieves relevant chunks during chat generation

## Main pieces

- Chat controller: receives chat requests
- Gemini service: sends prompts to the model
- Knowledge base indexer: reads the PDF and indexes it on startup
- In-memory vector store: keeps embeddings in memory for retrieval

## Knowledge base

The app reads the PDF from:

- `src/main/resources/knowledge-base/resume.pdf`

The resume PDF is indexed automatically when the app starts.

## Configuration

Key properties live in `src/main/resources/application.yaml`:

- Gemini API configuration
- RAG toggle
- Knowledge base path

## Startup behavior

On startup:

1. The app loads the configured PDF
2. The `KnowledgeBaseIndexer` reads the PDF pages
3. The PDF content is split into chunks
4. Chunks are embedded and added to the vector store
5. Chat calls can retrieve the most relevant information before generating the answer

## Notes

- This is an in-memory vector store, so data is lost when the application stops.
- The project is intentionally simple and suited for local demos or learning.
- The PDF-based setup is the current default and is the recommended version.

## Typical run command

```bash
mvn spring-boot:run
```

## Example questions based on Meng Zhou's resume

Use questions that ask for facts or details from the loaded resume, for example:

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"u1","prompt":"What are Meng Zhou's core technical skills and areas of expertise according to the resume?"}'
```

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"u1","prompt":"What work experience or projects does Meng Zhou highlight in the resume?"}'
```

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"u1","prompt":"What education background is listed for Meng Zhou in the resume?"}'
```

These are realistic resume questions because the RAG pipeline searches the indexed PDF for the most relevant resume sections before generating the answer.

## How RAG is used in the chat flow

1. The app starts and runs the PDF indexer.
2. The `KnowledgeBaseIndexer` loads the resume from `src/main/resources/knowledge-base/resume.pdf`.
3. The resume is split into smaller text chunks.
4. Each chunk is embedded and stored in the in-memory vector database.
5. When a user sends a question to `/api/chat`, the chat service adds:
   - chat memory for conversation history
   - `QuestionAnswerAdvisor` for vector retrieval
6. The advisor searches the vector store for chunks most similar to the user's question.
7. The most relevant resume sections are added to the prompt as context.
8. Gemini receives the user question plus the retrieved resume details and answers using that information.

So the final answer is grounded in Meng Zhou's resume rather than a generic AI answer.

## Example of a more specific resume question


lsof -ti :8080 | xargs kill -9


```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"u1","prompt":"According to Meng Zhou's resume, what technical achievements or experience are most relevant to software engineering roles?"}'
```

This is a strong RAG test because the system must find the matching resume passages and answer based on them.
