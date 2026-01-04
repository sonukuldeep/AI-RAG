package com.rag.ai_rag.retrieval;

import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.logging.Logger;

//@Component
//public class RagRetriever {
//
//    private static final Logger log = Logger.getLogger(RagRetriever.class.getName());
//    private final VectorStore vectorStore;
//
//    public RagRetriever(VectorStore vectorStore) {
//        this.vectorStore = vectorStore;
//    }
//
//    public List<Document> retrieve(String query) {
//        SearchRequest request = SearchRequest.builder().query(query).topK(5).build();
//        List<Document> docs = vectorStore.similaritySearch(request);
//
//        log.info("📚 Retrieved " + docs.size() + " documents");
//        docs.forEach(doc ->
//                log.info(" - id=" + doc.getId()
//                        + ", source=" + doc.getMetadata().get("source"))
//        );
//
//        return docs;
//    }
//}
//

@Component
public class RagRetriever {

    private static final Logger log = Logger.getLogger(RagRetriever.class.getName());
    private final VectorStore vectorStore;

    public RagRetriever(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public List<Document> retrieve(String query) {

        SearchRequest request = SearchRequest.builder()
                .query(query)
                .topK(5)
                .build();

        List<Document> docs = vectorStore.similaritySearch(request);

        // Add citation IDs
        for (int i = 0; i < docs.size(); i++) {
            docs.get(i).getMetadata().put("citation", "[" + (i + 1) + "]");
        }

        docs.forEach(doc ->
                log.info(doc.getMetadata().get("citation")
                        + " source=" + doc.getMetadata().get("source")
                        + ", page=" + doc.getMetadata().get("page"))
        );

        return docs;
    }
}
