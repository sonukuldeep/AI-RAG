package com.rag.ai_rag.rewrite;

import com.rag.ai_rag.agent.AgentMetrics;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

@Component
public class QueryRewriter {
    private final AgentMetrics metrics;
    private final ChatClient chatClient;

    public QueryRewriter(AgentMetrics metrics, OllamaChatModel model) {
        this.metrics = metrics;
        this.chatClient = ChatClient.builder(model).build();
    }

    public String rewriteIfNeeded(String query) {
        if (query.length() > 80 || query.contains("\"")) {
            return query; // already specific
        }
        return rewrite(query);
    }

    public String rewrite(String query) {
        metrics.queryRewritten();
        return chatClient
                .prompt()
                .system("""
                    You improve search queries for vector databases.

                    Rules:
                    - Make the query more specific
                    - Preserve original intent
                    - Do NOT add new entities or facts
                    - Output ONLY the rewritten query
                    """)
                .user(query)
                .call()
                .content();
    }
}

