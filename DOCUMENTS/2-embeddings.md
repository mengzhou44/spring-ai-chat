# 2. Embeddings in RAG

## What are embeddings?
Embeddings are numerical vector representations of text. They let a system compare meaning, not just exact words. Similar concepts appear close together in vector space.

## How it works
1. Documents are chunked.
2. Each chunk is sent to an embedding model.
3. The model returns a vector.
4. The vector is stored in a vector database.
5. User questions are also embedded and matched against nearby vectors.

## Why embeddings matter
Embeddings permit semantic search. A user asking about "billing issue" can match content discussing "payment problem" even if the words are different.

## Enterprise challenges
- Domain-specific vocabulary may need specialized embedding models.
- Embedding quality can drift across model versions.
- Large-scale embedding pipelines can be expensive.

## Common problems
- Generic embeddings are weak for specialized documents.
- Old embeddings are not refreshed after document updates.
- Overly long chunks dilute meaning.

## Interview questions
- What is an embedding?
- Why are embeddings useful in RAG?
- How is semantic retrieval different from keyword search?
- When would you choose a domain-specific embedding model?

## Short takeaway
Embeddings are the semantic layer that connects queries to the most relevant knowledge in a RAG pipeline.



## Embeddings — Interview Answers

**1. What is an embedding?**

An embedding is a **numeric vector representation of text** that captures its semantic meaning. Similar pieces of text are mapped to vectors that are close to each other in the embedding space.

For example, the sentences:

```text
"How can I reset my password?"
"I forgot my password. How do I change it?"
```

have different words but similar meanings, so their embeddings should be relatively close.

---

**2. Why are embeddings useful in RAG?**

Embeddings allow us to perform **semantic similarity search**.

In a RAG system, we convert documents into embeddings and store them in a vector database. When a user asks a question, we also convert the question into an embedding and search for document chunks with similar vectors.

The basic flow is:

```text
Documents
   ↓
Chunking
   ↓
Embedding model
   ↓
Vector embeddings
   ↓
Vector database

User question
   ↓
Embedding model
   ↓
Query embedding
   ↓
Similarity search
   ↓
Relevant chunks
   ↓
LLM
```

This allows RAG to retrieve information based on **meaning**, not just exact words.

---

**3. How is semantic retrieval different from keyword search?**

**Keyword search** looks primarily for exact or related words in the text.

For example, if the document says:

```text
"The employee may terminate the agreement..."
```

and the user asks:

```text
"How can a worker end the contract?"
```

A pure keyword search may struggle because "worker," "end," and "contract" don't exactly match "employee," "terminate," and "agreement."

**Semantic retrieval** uses embeddings to compare meaning, so it can recognize that these expressions are conceptually similar.

In simple terms:

```text
Keyword search → "Do the words match?"

Semantic search → "Does the meaning match?"
```

In enterprise RAG, we can also use **hybrid search**, combining keyword search with semantic/vector search to get the benefits of both.

---

**4. When would you choose a domain-specific embedding model?**

I would consider a domain-specific embedding model when the application contains **specialized terminology, language, or concepts** that a general-purpose embedding model may not represent well.

Examples include:

* Medical documents
* Legal contracts
* Financial documents
* Scientific research
* Highly specialized technical documentation

For example, in a medical application, terms such as "myocardial infarction" and "heart attack" need to be recognized as semantically related. A domain-specific model may perform better on this type of terminology.

However, I wouldn't automatically choose a domain-specific model. I would **benchmark it against a strong general-purpose embedding model using our actual enterprise data and queries**.

I would compare things such as:

* Retrieval precision and recall
* Relevant-document ranking
* Answer quality
* Latency
* Cost
* Model size and infrastructure requirements

So the key principle is:

> **Choose a domain-specific embedding model when it provides measurable retrieval improvements for the target domain that justify its additional complexity or cost.**

