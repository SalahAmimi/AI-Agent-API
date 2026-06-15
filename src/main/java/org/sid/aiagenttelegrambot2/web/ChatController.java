package org.sid.aiagenttelegrambot2.web;

import org.sid.aiagenttelegrambot2.agents.AIAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private AIAgent aiAgent;

    public ChatController(AIAgent aiAgent) {
        this.aiAgent = aiAgent;
    }

    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(String query){
        return aiAgent.askAgent(new Prompt(query));
    }

    @GetMapping(value = "/chat-", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(
            @RequestParam String query,
            @RequestParam String conversationId
    ) {
        return aiAgent.askAgent(query, conversationId);
    }
}
