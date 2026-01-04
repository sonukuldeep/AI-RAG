package com.rag.ai_rag.agent;

import com.rag.ai_rag.context.RagContextBuilder;
import com.rag.ai_rag.prompt.AgentPromptProvider;
import com.rag.ai_rag.retrieval.RagRetriever;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class AgentChatService {

    private static final Logger log = Logger.getLogger(AgentChatService.class.getName());
    private final AgentMetrics metrics;
    private final ChatClient chatClient;
    private final RoutingAgent routingAgent;
    private final RagRetriever retriever;
    private final RagContextBuilder contextBuilder;
    private final AgentPromptProvider promptProvider;

    public AgentChatService(
            AgentMetrics metrics, OllamaChatModel model,
            RoutingAgent routingAgent,
            RagRetriever retriever,
            RagContextBuilder contextBuilder,
            AgentPromptProvider promptProvider
    ) {
        this.metrics = metrics;
        this.chatClient = ChatClient.builder(model).build();
        this.routingAgent = routingAgent;
        this.retriever = retriever;
        this.contextBuilder = contextBuilder;
        this.promptProvider = promptProvider;
    }

    public String chat(String message) {

        metrics.userQuery(message);

        if (routingAgent.shouldUseRag(message)) {
            metrics.ragExecuted();
            return ragFlow(message);
        }

        metrics.directExecuted();
        return directFlow(message);
    }

    private String ragFlow(String message) {

        var docs = retriever.retrieve(message);
        var context = contextBuilder.build(docs);

        return chatClient
                .prompt()
                .system(promptProvider.systemPrompt())
                .user("""
                Context:
                %s

                Question:
                %s

                Answer with citations.
                """.formatted(context, message))
                .call()
                .content();
    }


    private String directFlow(String message) {
        return chatClient
                .prompt()
                .system(promptProvider.directPrompt())
                .user(message)
                .call()
                .content();
    }
}
