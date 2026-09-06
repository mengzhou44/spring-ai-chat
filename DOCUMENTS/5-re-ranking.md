# 5. Re-ranking in RAG

## What is re-ranking?
Re-ranking is the process of taking the initial retrieved candidates and ranking them again with a stronger model or heuristic to improve relevance before prompt construction.

## How it works
1. First-pass retrieval returns a broad candidate set.
2. The re-ranker scores each candidate by relevance to the user query.
3. Only the strongest results are kept.
4. These are passed into the LLM as context.

## Why it matters
Initial retrieval is often broad, while re-ranking improves precision and reduces noise. This makes the final prompt more accurate and concise.

## Enterprise challenges
- Added latency and cost.
- Need for source quality, trust, and recency.
- Balancing ranking quality with real-time performance.

## Common problems
- Too many low-value chunks in the prompt.
- Ranking based only on similarity, not credibility.
- Latency penalties for large candidate sets.

## Interview questions
- Why do we need a re-ranking step?
- What is the difference between retrieval and re-ranking?
- When would you use a cross-encoder model?
- How do you balance quality and latency?

## Short takeaway
Re-ranking improves the final evidence set the model sees, which helps answer quality and reduces token waste.
