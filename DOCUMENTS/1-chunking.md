# 1. Chunking in RAG

## What is chunking?
Chunking is the process of splitting a long document into smaller text units before embedding and retrieval. In RAG, a large PDF or knowledge base is usually divided into segments so the system can search and reason over the most relevant parts.

## How it works
A typical pipeline is:
1. Read the document.
2. Clean and normalize the text.
3. Split it into paragraphs, sentences, or token-based chunks.
4. Add metadata such as page, section, and source.
5. Embed each chunk and store it in a vector database.

## Why it matters
Good chunking improves retrieval accuracy and avoids noisy context. If chunks are too large, the model sees too much irrelevant text. If chunks are too small, it may lose important context.

## Enterprise challenges
- Mixed formats such as PDFs, tables, and scanned documents.
- Large policy or legal documents with section boundaries.
- Keeping enough context while staying within token limits.

## Common problems
- Chunk size is too large or too small.
- No overlap between chunks.
- Breaking tables or code blocks badly.
- Losing metadata and source traceability.

## Interview questions
- Why do we chunk documents before indexing them?
- What is the difference between fixed-size and semantic chunking?
- How do you choose chunk size for enterprise documents?
- Why is overlap useful in chunking?

## Short takeaway
Chunking is one of the most important design choices in RAG because it directly affects retrieval quality and answer quality.



### RAG Chunking — Interview Answers

**1. Why do we chunk documents before indexing them?**

We chunk documents because embedding and retrieval work better with smaller, focused pieces of text. If we embed an entire large document as one vector, the embedding represents many different topics, which can reduce retrieval precision. By splitting the document into smaller chunks, each chunk can be embedded and retrieved independently.

The goal is to **improve retrieval precision, preserve relevant context, and keep the amount of information sent to the LLM manageable.**

---

**2. What is the difference between fixed-size and semantic chunking?**

**Fixed-size chunking** splits a document based on a predefined size, such as 500 tokens. It is simple, fast, and predictable, but it can sometimes split a sentence, paragraph, or concept in the middle.

**Semantic chunking** splits the document based on meaning or natural boundaries, such as paragraphs, sections, topics, or changes in meaning. It generally preserves context better but can be more complex and computationally expensive.

So, **fixed-size chunking prioritizes simplicity and consistency, while semantic or structure-aware chunking prioritizes preserving meaning and context.**

---

**3. How do you choose chunk size for enterprise documents?**

There is no universal chunk size. I consider the **document type, information density, query patterns, embedding model, LLM context window, and retrieval requirements.**

I would start with a reasonable baseline, for example **300–800 tokens**, and then evaluate retrieval quality. Smaller chunks can provide more precise retrieval but may lose context, while larger chunks preserve more context but may reduce precision.

For enterprise RAG, I would not choose the chunk size arbitrarily. I would **experiment with different sizes and evaluate retrieval precision, recall, and the quality of the final generated answers.**

---

**4. Why is overlap useful in chunking?**

Overlap helps preserve context across chunk boundaries. Without overlap, an important sentence or concept could be split between two chunks, making it harder for the retriever to retrieve the complete information.

For example:

```text
Chunk 1: A B C D E F
Chunk 2:       D E F G H I
              ← overlap →
```

The overlapping portion gives the second chunk some context from the first chunk.

So, **overlap reduces the risk of losing important information at chunk boundaries.** However, too much overlap creates more chunks, increases embedding and storage costs, and can lead to redundant retrieval. Therefore, overlap should also be tuned based on the document and retrieval performance.

---

### Short Interview Summary

> **We chunk documents to improve retrieval precision and make the information manageable for embeddings and the LLM. Fixed-size chunking is simple and predictable, while semantic or structure-aware chunking tries to preserve meaningful boundaries. For enterprise documents, I choose chunk size based on document structure, query patterns, the embedding model, and retrieval performance, and I validate it experimentally. Overlap helps preserve context across chunk boundaries and prevents important information from being lost when a concept spans two chunks, but excessive overlap increases cost and redundancy.**
