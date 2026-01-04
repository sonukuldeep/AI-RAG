//package com.rag.ai_rag.rag;
//
//import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.stereotype.Component;
//
//import java.util.logging.Logger;
//
//@Component
//public class RagAdvisorProvider {
//
//    private static final Logger log = Logger.getLogger(RagAdvisorProvider.class.getName());
//    private final VectorStore vectorStore;
//
//    public RagAdvisorProvider(VectorStore vectorStore) {
//        this.vectorStore = vectorStore;
//    }
//
//    public QuestionAnswerAdvisor ragAdvisor() {
//        return QuestionAnswerAdvisor.builder(vectorStore)
//                .build();
//    }
//}
//
