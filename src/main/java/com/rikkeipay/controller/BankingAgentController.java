package com.rikkeipay.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private static final Logger log =
            LoggerFactory.getLogger(BankingAgentController.class);

    private final ChatClient chatClient;
    private final ToolCallback bankTransferTool;

    public BankingAgentController(
            ChatClient chatClient,
            ToolCallback bankTransferTool
    ) {
        this.chatClient = chatClient;
        this.bankTransferTool = bankTransferTool;
    }

    @GetMapping("/chat")
    public String chat(
            @RequestParam String prompt,
            @RequestParam(defaultValue = "default-user") String conversationId
    ) {

        log.info("============================================================");
        log.info("[BankingAgent] New conversation request");
        log.info("[BankingAgent] conversationId={}", conversationId);
        log.info("[BankingAgent] userPrompt={}", prompt);

        String response = chatClient
                .prompt()
                .user(prompt)
                .tools(bankTransferTool)
                .advisors(advisor -> advisor.param(
                        ChatMemory.CONVERSATION_ID,
                        conversationId
                ))
                .call()
                .content();

        log.info("[BankingAgent] Agent response={}", response);
        log.info("============================================================");

        return response;
    }
}