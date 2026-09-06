package com.example.geminidemo.ai;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

@Component
public class KnowledgeBaseIndexer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(KnowledgeBaseIndexer.class);

    private final VectorStore vectorStore;
    private final ResourceLoader resourceLoader;
    private final boolean ragEnabled;
    private final String knowledgeBasePath;
    private final int chunkSize;
    private final int chunkOverlap;

    public KnowledgeBaseIndexer(
            VectorStore vectorStore,
            ResourceLoader resourceLoader,
            @Value("${app.rag.enabled:true}") boolean ragEnabled,
            @Value("${app.rag.knowledge-base:classpath:knowledge-base/resume.pdf}") String knowledgeBasePath,
            @Value("${app.rag.chunk.size:800}") int chunkSize,
            @Value("${app.rag.chunk.overlap:150}") int chunkOverlap) {
        this.vectorStore = vectorStore;
        this.resourceLoader = resourceLoader;
        this.ragEnabled = ragEnabled;
        this.knowledgeBasePath = knowledgeBasePath;
        this.chunkSize = chunkSize;
        this.chunkOverlap = chunkOverlap;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!ragEnabled) {
            log.info("RAG indexing is disabled (app.rag.enabled=false)");
            return;
        }

        Resource resource = resourceLoader.getResource(knowledgeBasePath);
        if (!resource.exists()) {
            throw new IllegalStateException("Knowledge base file not found: " + knowledgeBasePath);
        }

        List<Document> pages = new PagePdfDocumentReader(resource).get();
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(chunkSize)
                .withKeepSeparator(false)
                .build();
        List<Document> chunks = splitter.apply(pages);
        vectorStore.add(chunks);

        log.info(
            "Indexed knowledge base from {}. pages={}, chunks={}, chunkSize={}, chunkOverlap={}",
            knowledgeBasePath,
            pages.size(),
            chunks.size(),
            chunkSize,
            chunkOverlap
        );
    }
}
