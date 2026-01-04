package com.rag.ai_rag.context;

import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RagContextBuilder {

    public String build(List<Document> docs) {
        return docs.stream()
                .map(doc -> """
                    %s %s
                    """.formatted(
                        doc.getMetadata().get("citation"),
                        doc.getText()
                ))
                .collect(Collectors.joining("\n\n"));
    }
}


