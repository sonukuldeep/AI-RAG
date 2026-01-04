package com.rag.ai_rag.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

@Component
public class AnswerValidator {

    private final ChatClient chatClient;

    public AnswerValidator(OllamaChatModel model) {
        this.chatClient = ChatClient.builder(model).build();
    }

    public boolean isAnswerGrounded(String answer, String context) {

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
