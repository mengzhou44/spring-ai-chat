# 4. Retrieval in RAG

## What is retrieval?
Retrieval is the process of finding the most relevant document chunks for a user question before the LLM generates a response. It grounds the model in external, relevant knowledge.

## How it works
Typical retrieval flow:
1. User submits a question.
2. The query is embedded.
3. The vector database searches for relevant chunks.
4. Top-k results are returned.
5. Those chunks are added to the prompt.

## Retrieval strategies
- Dense retrieval using embeddings.
- Sparse retrieval using keywords.
- Hybrid retrieval combining both.
- Metadata filtering by department, date, and document type.

## Enterprise challenges
- Ambiguous queries.
- Multi-tenant access restrictions.
- Retrieval quality in specialized domains.

## Common problems
- Returning semantically related but irrelevant content.
- Too many low-value results.
- Not filtering by user permissions or source restrictions.

## Interview questions
- What is the purpose of retrieval in RAG?
- Why is hybrid retrieval often better than pure vector retrieval?
- How do you improve retrieval for vague user questions?
- When should metadata filters be applied?

## Short takeaway
Retrieval decides which evidence the model sees before it answers, so it is a critical step in any RAG system.


### Interview Questions — Retrieval in RAG

**1. What is the purpose of retrieval in RAG?**
The purpose of retrieval is to find the most relevant information from a knowledge base and provide it to the LLM as context. This allows the LLM to generate answers based on specific, up-to-date, or domain-specific information instead of relying only on its training data.

**2. Why is hybrid retrieval often better than pure vector retrieval?**
Hybrid retrieval combines **semantic/vector search** with **keyword search**. Vector search is good at understanding the meaning of a query, while keyword search is better at finding exact terms such as product IDs, names, error codes, or technical terms. Combining both approaches improves recall and precision, especially for enterprise documents.

**3. How do you improve retrieval for vague user questions?**
For vague questions, I can improve retrieval by first **rewriting or expanding the query** to make the user's intent clearer. I can also use conversation history to understand the context, generate multiple search queries, and combine their results. Then I can rerank the retrieved documents to sso this meta filter apply to telect the most relevant chunks before sending them to the LLM.


**4. When should metadata filters be applied?**
Metadata filters should be applied when the query contains constraints such as **document type, department, date, product, customer, region, or access permissions**. Applying filters during retrieval reduces irrelevant results and improves both accuracy and performance. For example, if a user asks about the 2025 HR policy, I can filter by `department=HR` and `year=2025` before performing semantic retrieval.

