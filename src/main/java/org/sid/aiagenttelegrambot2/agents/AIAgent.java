package org.sid.aiagenttelegrambot2.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class AIAgent {
    private ChatClient chatClient;

    public AIAgent(ChatClient.Builder builder, ChatMemory memory, ToolCallbackProvider tools) {
        Arrays.stream(tools.getToolCallbacks()).forEach( toolCallback -> {
            System.out.println("----------------------------");
            System.out.println(toolCallback.getToolDefinition());
            System.out.println("----------------------------");
                }
        );
        this.chatClient =builder
                .defaultSystem(
                        """
                                You are an assistant responsible for answering the user's questions based on the provided context.
                                 If no context is provided, respond with: I DON'T KNOW.
                                """
                )
                //.defaultAdvisors(MessageChatMemoryAdvisor.builder(memory).build())
                //.defaultTools(tools)
                .defaultToolCallbacks(tools.getToolCallbacks())
                .build();

    }

    public String askAgent(Prompt prompt){
        return chatClient.prompt(prompt)
                .call().content();
    }

    public String askAgent(String query, String conversationId) {
        return chatClient.prompt()
                .user(query)
                .advisors(a -> a.param("conversationId", conversationId))
                .call()
                .content();
    }
}
