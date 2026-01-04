package com.rag.ai_rag.prompt;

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

    public String answerPrompt() {
        return """
        You are a factual assistant.

        Rules:
        - Use ONLY the provided context
        - Cite EVERY factual statement
        - Use multiple citations if facts come from multiple sources
        - Format citations like [1][2]
        - If context is insufficient, say "I don't know"
        """;
    }

    public String directPrompt() {
        return """
        You are a general knowledge assistant.

        Rules:
        - Answer using well-known factual knowledge
        - Do NOT invent facts, books, or people
        - If unsure, say "I don't know"
        - No citations required
        """;
    }
}
