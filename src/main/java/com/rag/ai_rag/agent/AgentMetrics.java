package com.rag.ai_rag.agent;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

@Component
public class AgentMetrics {

    private static final Logger log = Logger.getLogger(AgentMetrics.class.getName());

    private final AtomicInteger answerValidations = new AtomicInteger(0);
    private final AtomicInteger queryRewrites = new AtomicInteger(0);
    private final AtomicInteger ragExecutions = new AtomicInteger(0);
    private final AtomicInteger directExecutions = new AtomicInteger(0);

    public void ragExecuted() {
        logCount("RAG flow executed", ragExecutions.incrementAndGet());
    }

    public void directExecuted() {
        logCount("DIRECT flow executed", directExecutions.incrementAndGet());
    }

    public void answerValidated() {
        logCount("AnswerValidator invoked", answerValidations.incrementAndGet());
    }

    public void queryRewritten() {
        logCount("QueryRewriter invoked", queryRewrites.incrementAndGet());
    }

    public String userQuery(String message) {
        return "👤 User message: " + message;
    }

    public String routeDecision(String decision) {
        return "🧠 Routing decision = " + decision;
    }

    private void logCount(String name, int count) {
        log.info("📊 " + name + " → total calls = " + count);
    }
}
