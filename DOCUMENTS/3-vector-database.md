# 3. Vector Database in RAG

## What is a vector database?
A vector database stores embeddings and supports similarity search. It finds the chunks closest to a user question using vector distance rather than plain text matching.

## How it works
1. Each chunk is embedded.
2. The vector is stored with metadata such as page, source, section, and timestamp.
3. A query is embedded at runtime.
4. Approximate nearest-neighbor search retrieves the most relevant chunks.
5. Those chunks are sent to the LLM as context.

## Why it matters
Vector search makes semantic retrieval fast and scalable. It is much more practical than comparing every text string directly in a large corpus.

## Enterprise challenges
- Scale and latency under heavy traffic.
- Metadata filtering and access control.
- Re-indexing after document updates.

## Common problems
- Using in-memory storage for production workloads.
- Not keeping useful metadata.
- Ignoring re-indexing strategy.

## Interview questions
- What is a vector database and why do we need it?
- What is approximate nearest-neighbor search?
- Why is metadata important in a vector store?
- When do you choose a managed vector database instead of an in-memory one?

## Short takeaway
A vector database is the retrieval engine that makes semantic search practical in real RAG systems.
