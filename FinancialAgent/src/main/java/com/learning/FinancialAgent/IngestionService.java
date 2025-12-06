package com.learning.FinancialAgent;

import java.util.logging.Logger;

import org.springframework.ai.reader.pdf.ParagraphPdfDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import org.springframework.core.io.Resource;

@Component
public class IngestionService implements CommandLineRunner {

    private static final Logger logger = Logger.getLogger(IngestionService.class.getName());
    private VectorStore vectorStore;
    @Value("classpath:/docs/article_thebeatoct2024.pdf")
    private Resource pdfResource;

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) throws Exception {
        var pdfReader = new ParagraphPdfDocumentReader(pdfResource);
        TextSplitter splitter = new TokenTextSplitter(200, 50, 0, 0, false);
        vectorStore.accept(splitter.apply(pdfReader.get()));
        logger.info("Ingestion completed successfully.");
    }

}
