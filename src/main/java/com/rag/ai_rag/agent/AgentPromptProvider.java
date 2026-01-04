package com.rag.ai_rag.agent;

import org.springframework.stereotype.Component;

@Component
public class AgentPromptProvider {

    public String systemPrompt() {
        return """
        You are a helpful AI assistant.

        Rules:
        - Use ONLY the provided context when answering.
        - If the answer is not in the context, say "I don't know".
        - Do not hallucinate.
        - Be concise and factual.
        """;
    }
}
