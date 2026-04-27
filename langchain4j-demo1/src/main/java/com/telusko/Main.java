package com.telusko;

import dev.langchain4j.model.anthropic.AnthropicChatModel;

public class Main {

    public static void main(String[] args) {

        // Anthropic implementation: https://docs.langchain4j.dev/integrations/language-models/anthropic

        AnthropicChatModel model = AnthropicChatModel.builder()
                .apiKey("<your-anthropic-api-key>")
                .modelName("claude-sonnet-4-5")
                .build();
        String answer = model.chat("Tell me about telusko platform");
        System.out.println(answer);
    }
}