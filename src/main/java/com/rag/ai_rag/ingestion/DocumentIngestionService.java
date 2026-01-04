package com.rag.ai_rag.ingestion;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@ConditionalOnProperty(
        name = "rag.ingestion.enabled",
        havingValue = "true"
)
@Service
public class DocumentIngestionService implements CommandLineRunner {

    private static final Logger log = Logger.getLogger(String.valueOf(DocumentIngestionService.class));

    @Value("classpath:/pdf/The-Murders-in-the-Rue-Morgue-by-Edgar-Allan-Poe-PDF-Book.pdf")
    private Resource resource;
    private final VectorStore vectorStore;

    public DocumentIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) throws Exception {
        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(resource);
        TextSplitter textSplitter = new TokenTextSplitter(400, 200, 20, 10000, true);
        List<Document> documents = textSplitter.split(tikaDocumentReader.read());
        log.info("Started Ingesting doc");
        vectorStore.accept(documents);
        log.info("Completed Ingesting doc");
    }
}

