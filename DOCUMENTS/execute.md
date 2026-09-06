# Phase 1: Make retrieval configurable

## Objective
Turn the current demo-grade RAG flow into a configurable and observable retrieval pipeline. The goal is to improve answer quality before adding more advanced enterprise features like metadata filtering, query rewriting, reranking, and hybrid search.

## Scope
This phase focuses on:
- chunking configuration
- chunk overlap
- top-k tuning
- metadata capture
- retrieval and indexing logging
- baseline evaluation of retrieval quality

## Relevant project files
- src/main/java/com/example/geminidemo/ai/KnowledgeBaseIndexer.java
- src/main/resources/application.yaml
- src/main/java/com/example/geminidemo/service/GeminiService.java

---

## Tasks

### 1. Review the current indexing flow
- Confirm the current flow:
  - PDF is read with `PagePdfDocumentReader`
  - text is chunked with `TokenTextSplitter`
  - chunks are added to the in-memory `VectorStore`
- Identify the default behavior in `KnowledgeBaseIndexer.run()`
- Record the exact current setup before changing it

Acceptance criteria:
- the team agrees on the current chunking and indexing flow
- all tuning decisions are traceable to the existing code

### 2. Externalize chunking configuration
- Add configurable values in `application.yaml` for:
  - chunk size
  - chunk overlap
  - maximum tokens per chunk
  - chunking strategy
- Replace hardcoded defaults in `KnowledgeBaseIndexer` with configuration-driven values

Example properties:
- `app.rag.chunk.size`
- `app.rag.chunk.overlap`
- `app.rag.chunk.max-token-count`

Acceptance criteria:
- no code change is required to adjust chunk size or overlap
- defaults remain safe for local development

### 3. Tune chunk overlap and chunk size
- Start with:
  - chunk size: 500–800 tokens
  - overlap: 10–20%
- Run sample questions against the resume PDF and check whether chunk boundaries break important context
- Adjust overlap until important concepts remain intact across chunks

Acceptance criteria:
- chunk boundaries preserve sentence and section continuity
- retrieval quality is stable for multi-sentence questions

### 4. Add metadata to indexed documents
- Add metadata such as:
  - `source`
  - `documentType`
  - `category`
  - `fileName`
  - `processedAt`
  - `tenantId`
- Keep metadata simple in Phase 1 but prepare the structure for later filtering

Acceptance criteria:
- each chunk can be traced back to its source document
- metadata is available for future access filtering and audit logs

### 5. Make top-k retrieval configurable
- Review how retrieval is built in `GeminiService`
- Add a configurable `top-k` value for retrieval candidates
- Start with:
  - default top-k = 5
  - then evaluate 3, 5, 8, and 10

Acceptance criteria:
- one config value controls retrieval count
- retrieval quality can be compared across multiple settings

### 6. Add indexing and retrieval logs
- Log:
  - number of pages read
  - number of chunks created
  - chunk size and overlap used
  - source file path
  - vector store size after indexing
  - retrieval count requested
  - retrieval result count returned
- Log when indexing is skipped or disabled

Acceptance criteria:
- operators can debug retrieval quality from logs alone
- indexing decisions are visible without reading code

### 7. Build a basic retrieval test set
- Create a small list of representative questions for the PDF/knowledge base
- Examples:
  - “Tell me about the candidate’s skills.”
  - “What technologies appear in the resume?”
  - “What experience is related to backend development?”
  - “Which projects show AI or cloud expertise?”
- Record expected relevant chunks or sections for each question

Acceptance criteria:
- tests cover exact, broad, and contextual questions
- retrieval quality can be compared before and after tuning

### 8. Benchmark baseline quality
- Measure:
  - whether the answer includes the right source chunk
  - whether relevant context is retrieved
  - whether irrelevant chunks dominate the result
  - latency and token cost
- Document the baseline before advanced RAG improvements

Acceptance criteria:
- a clear quality baseline exists
- changes in chunking and top-k can be compared against the baseline

### 9. Document tuning decisions
- Record each experiment in a lightweight note:
  - config values used
  - queries tested
  - relevant chunks retrieved
  - quality outcome
  - next change to try

Acceptance criteria:
- tuning decisions are reproducible
- future developers can understand why settings were chosen

---

## Definition of done for Phase 1
Phase 1 is complete when all of the following are true:

- chunk size and overlap are configurable through `application.yaml`
- `KnowledgeBaseIndexer` reads config instead of using fixed defaults
- `top-k` is configurable and tested
- metadata is attached to indexed documents
- indexing and retrieval logs are visible
- a basic retrieval-quality baseline exists
- the project is ready for Phase 2 features like metadata filtering and query rewriting

---

## Phase 1 success criteria
The implementation is considered successful if:
- retrieval results are more consistent for common questions
- chunk boundaries better preserve meaning
- low-noise retrieval is observable in logs
- the app is easier to tune without redeploying code changes

---

## Recommended immediate next steps
1. Add config properties in `application.yaml`
2. Update `KnowledgeBaseIndexer` to read them
3. Add metadata fields
4. Add retrieval logs
5. Run a few sample queries and record baseline results
6. Move to Phase 2 only after these are stable

## Notes
This phase should stay focused on retrieval quality and configurability. It should not yet introduce heavy enterprise complexity such as:
- hybrid search
- reranking
- access control
- document-level authorization
- persistent vector database strategy
