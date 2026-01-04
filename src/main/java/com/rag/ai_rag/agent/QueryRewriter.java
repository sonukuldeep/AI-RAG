package com.rag.ai_rag.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

@Component
public class QueryRewriter {

    private final ChatClient chatClient;

    public QueryRewriter(OllamaChatModel model) {
        this.chatClient = ChatClient.builder(model).build();
    }

    public String rewrite(String query) {
        return chatClient
                .prompt()
                .system("""
                    You improve search queries for vector databases.

                    Rules:
                    - Make the query more specific
                    - Preserve original intent
                    - Output ONLY the rewritten query
                    """)
                .user(query)
                .call()
                .content();
    }
}

