# 6. Context Construction in RAG

## What is context construction?
Context construction is the process of turning retrieved evidence into a clean prompt for the LLM. This includes the question, relevant chunks, memory, and task instructions.

## How it works
A good prompt usually includes:
- system instructions
- user question
- retrieved evidence
- previous conversation context if needed
- output constraints

The goal is to keep the prompt compact while preserving the most relevant facts.

## Enterprise challenges
- Prompt length and cost management.
- Too much irrelevant data lowers model quality.
- Document structure and traceability must be preserved.

## Common problems
- Overloading the prompt with noisy chunks.
- Mixing sources without clear boundaries.
- Losing hierarchy and provenance.

## Interview questions
- Why is context construction important in RAG?
- What happens if you include too much irrelevant context?
- How do you decide what to include from the retrieved data?
- How do you preserve source attribution in the prompt?

## Short takeaway
Context construction turns raw retrieval results into a usable, grounded prompt that the LLM can reason about more effectively.
