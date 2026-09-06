package com.example.geminidemo.ai.tools;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class DocumentReaderTool {

    private static final Logger log = LoggerFactory.getLogger(DocumentReaderTool.class);
    private static final Path DOCUMENTS_DIR = Path.of(System.getProperty("user.dir"), "DOCUMENTS");

    @Tool(description = "Read a file from the project DOCUMENTS folder by its file name, such as summary.md or plan.md.")
    public String readDocument(@ToolParam(description = "The file name in the DOCUMENTS folder to read") String fileName) {
        log.info("=== TOOL INVOKED: DocumentReaderTool === fileName={}", fileName);

        if (fileName == null || fileName.isBlank()) {
            return "Document file name is required.";
        }

        String sanitized = fileName.trim();
        if (sanitized.contains("..") || Path.of(sanitized).isAbsolute()) {
            log.warn("=== TOOL REJECTED: DocumentReaderTool === invalidFileName={}", fileName);
            return "Invalid file name. Only a file inside the DOCUMENTS folder may be read.";
        }

        Path target = DOCUMENTS_DIR.resolve(sanitized).normalize();
        if (!target.startsWith(DOCUMENTS_DIR)) {
            log.warn("=== TOOL REJECTED: DocumentReaderTool === invalidResolvedPath={}", target);
            return "Invalid file name. Only a file inside the DOCUMENTS folder may be read.";
        }

        if (!Files.exists(target) || !Files.isRegularFile(target)) {
            String message = "Document not found: " + sanitized;
            log.warn("=== TOOL RESULT: DocumentReaderTool === {}", message);
            return message;
        }

        try {
            String content = Files.readString(target);
            log.info("=== TOOL RESULT: DocumentReaderTool === fileName={}, length={}", sanitized, content.length());
            return content;
        }
        catch (IOException ex) {
            String message = "Failed to read document: " + sanitized;
            log.error("=== TOOL ERROR: DocumentReaderTool === {}", message, ex);
            return message;
        }
    }
}
