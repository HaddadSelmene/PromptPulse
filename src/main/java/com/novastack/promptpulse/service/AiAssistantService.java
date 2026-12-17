
package com.novastack.promptpulse.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.SessionService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;

    public AiAssistantService(
            ChatClient.Builder builder,
            SessionService sessionService,
            SyncMcpToolCallbackProvider mcpTools) {

        this.chatClient = builder
                .defaultSystem(
                        "You are the PromptPulse assistant. " +
                                "Do not invent or estimate database usage figures. " +
                                "Only provide usage figures explicitly supplied by the application."
                )
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .defaultTools(mcpTools)
                .build();
    }

    public String chat(String message, String conversationId) {
        return chatClient.prompt()
                .user(message)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .content();
    }

    public Flux<String> stream(String message, String conversationId) {
        return chatClient.prompt()
                .user(message)
                .advisors(SessionAdvisors.session(conversationId))
                .stream()
                .content();
    }
}
