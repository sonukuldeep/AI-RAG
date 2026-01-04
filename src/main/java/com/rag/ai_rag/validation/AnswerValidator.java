package com.rag.ai_rag.validation;

import com.rag.ai_rag.agent.AgentMetrics;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

@Component
public class AnswerValidator {

    private final ChatClient chatClient;
    private final AgentMetrics metrics;

    public AnswerValidator(OllamaChatModel model, AgentMetrics metrics) {
        this.chatClient = ChatClient.builder(model).build();
        this.metrics = metrics;
    }

    public boolean isAnswerGrounded(String answer, String context) {
        metrics.answerValidated();

        String verdict = chatClient
                .prompt()
                .system("""
                    You are a strict verifier.

                    Rules:
                    - Answer YES or NO only
                    - Check if the answer is fully supported by the context
                    - If any claim is unsupported, answer NO
                    """)
                .user("""
                    Context:
                    %s

                    Answer:
                    %s
                    """.formatted(context, answer))
                .call()
                .content();

        return verdict.trim().equalsIgnoreCase("YES");
    }
}
