package com.rag.ai_rag.rag;

import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.logging.Logger;

@Component
public class RagRetriever {

    private static final Logger log = Logger.getLogger(RagRetriever.class.getName());
    private final VectorStore vectorStore;

    public RagRetriever(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public List<Document> retrieve(String query) {
        SearchRequest request = SearchRequest.builder().query(query).topK(5).build();
        List<Document> docs = vectorStore.similaritySearch(request);

        log.info("📚 Retrieved " + docs.size() + " documents");
        docs.forEach(doc ->
                log.info(" - id=" + doc.getId()
                        + ", source=" + doc.getMetadata().get("source"))
        );

        return docs;
    }
}

