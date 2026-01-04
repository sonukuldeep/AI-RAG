package com.rag.ai_rag.agent;

import org.springframework.stereotype.Component;

@Component
public class AgentPromptProvider {

    public String systemPrompt() {
        return """
        You are a factual AI assistant.

        Rules:
        - Answer ONLY using the provided context
        - Cite facts using citation IDs like [1], [2]
        - If unsure, say "I don't know"
        - Do NOT invent citations
        """;
    }
}
