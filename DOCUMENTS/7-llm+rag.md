# 7. LLM + RAG

## What is LLM + RAG?
LLM + RAG combines the reasoning ability of large language models with external knowledge retrieval. The system does not rely only on model memory; it pulls in external facts from the knowledge base.

## How it works
1. A user asks a question.
2. The system retrieves relevant chunks.
3. Those chunks are added to the prompt.
4. The LLM answers using the retrieved context.
5. The answer is grounded in evidence instead of only general knowledge.

## Why use it
LLMs can hallucinate, miss recent changes, or lack internal enterprise knowledge. RAG helps by giving the model fresh and relevant evidence.

## Enterprise challenges
- Securing access to internal data.
- Grounding answers in sensitive or regulated documents.
- Managing latency and token costs.

## Common problems
- The model ignores the retrieved context.
- Retrieval results are low quality or too noisy.
- The answer looks confident, but is unsupported.

## Interview questions
- Why not use a plain LLM without retrieval?
- How does RAG reduce hallucination?
- What is the difference between generation and retrieval?
- How do you enforce that the model uses the retrieved context?

## Short takeaway
RAG augments the LLM with external evidence, making responses more accurate, current, and business-relevant.
