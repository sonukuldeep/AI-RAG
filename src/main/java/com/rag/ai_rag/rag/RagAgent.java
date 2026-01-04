package com.rag.ai_rag.rag;

import com.rag.ai_rag.prompt.AgentPromptProvider;
import com.rag.ai_rag.validation.AnswerValidator;
import com.rag.ai_rag.rewrite.QueryRewriter;
import com.rag.ai_rag.context.RagContextBuilder;
import com.rag.ai_rag.retrieval.RagRetriever;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

@Service
public class RagAgent {

    private final RagRetriever retriever;
    private final RagContextBuilder contextBuilder;
    private final AnswerValidator validator;
    private final QueryRewriter rewriter;
    private final ChatClient chatClient;
    private final AgentPromptProvider promptProvider;

    public RagAgent(
            RagRetriever retriever,
            RagContextBuilder contextBuilder,
            AnswerValidator validator,
            QueryRewriter rewriter,
            OllamaChatModel model,
            AgentPromptProvider promptProvider) {

        this.retriever = retriever;
        this.contextBuilder = contextBuilder;
        this.validator = validator;
        this.rewriter = rewriter;
        this.chatClient = ChatClient.builder(model).build();
        this.promptProvider = promptProvider;
    }

    public String chat(String question) {

        // Step 1: Initial retrieval
        var docs = retriever.retrieve(question);
        var context = contextBuilder.build(docs);

        // Step 2: Answer
        String answer = generateAnswer(context, question);

        // Step 3: Validate
        if (validator.isAnswerGrounded(answer, context)) {
            return answer;
        }

        // Step 4: Retry with rewritten query
        String refinedQuery = rewriter.rewriteIfNeeded(question);

        docs = retriever.retrieve(refinedQuery);
        context = contextBuilder.build(docs);

        answer = generateAnswer(context, question);

        return answer;
    }

    private String generateAnswer(String context, String question) {
        return chatClient
                .prompt()
                .system(promptProvider.answerPrompt())
                .user("""
                    Context:
                    %s

                    Question:
                    %s
                    """.formatted(context, question))
                .call()
                .content();
    }
}

