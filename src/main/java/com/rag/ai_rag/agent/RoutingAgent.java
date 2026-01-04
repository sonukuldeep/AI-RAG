package com.rag.ai_rag.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public class RoutingAgent {

    private static final Logger log = Logger.getLogger(RoutingAgent.class.getName());
    private final AgentMetrics metrics;
    private static final String ROUTER_PROMPT = """
        You are an AI routing agent.

        Decide if the user's question requires document lookup.

        Reply with ONLY one word:
        - RAG
        - DIRECT
        """;

    private final ChatClient chatClient;

    public RoutingAgent(AgentMetrics metrics, OllamaChatModel model) {
        this.metrics = metrics;
        this.chatClient = ChatClient.builder(model).build();
    }

    public boolean shouldUseRag(String question) {
        String decision = chatClient
                .prompt()
                .system(ROUTER_PROMPT)
                .user(question)
                .call()
                .content()
                .trim();

        metrics.routeDecision(decision);
        return "RAG".equalsIgnoreCase(decision);
    }
}
