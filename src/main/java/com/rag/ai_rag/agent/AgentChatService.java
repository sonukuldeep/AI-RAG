package com.rag.ai_rag.agent;

import com.rag.ai_rag.rag.RagContextBuilder;
import com.rag.ai_rag.rag.RagRetriever;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class AgentChatService {

    private static final Logger log = Logger.getLogger(AgentChatService.class.getName());

    private final ChatClient chatClient;
    private final RoutingAgent routingAgent;
    private final RagRetriever retriever;
    private final RagContextBuilder contextBuilder;
    private final AgentPromptProvider promptProvider;

    public AgentChatService(
            OllamaChatModel model,
            RoutingAgent routingAgent,
            RagRetriever retriever,
            RagContextBuilder contextBuilder,
            AgentPromptProvider promptProvider
    ) {
        this.chatClient = ChatClient.builder(model).build();
        this.routingAgent = routingAgent;
        this.retriever = retriever;
        this.contextBuilder = contextBuilder;
        this.promptProvider = promptProvider;
    }

    public String chat(String message) {

        log.info("👤 User message: " + message);

        if (routingAgent.shouldUseRag(message)) {
            log.info("➡️ Executing RAG flow");
            return ragFlow(message);
        }

        log.info("➡️ Executing DIRECT flow");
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
                .system(promptProvider.systemPrompt())
                .user(message)
                .call()
                .content();
    }
}
