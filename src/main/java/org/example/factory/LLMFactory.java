package org.example.factory;

import org.example.factory.service.LLMService;
import org.example.factory.service.OpenAiLLMService;
import org.example.factory.service.QwenLLMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LLMFactory {

    public enum modelType {
        OPENAI,
        QWEN
    }

    @Autowired
    private OpenAiLLMService openAiLLMService;

    @Autowired
    private QwenLLMService qwenLLMService;

    public LLMService createLLMService(modelType type) {
        return switch (type) {
            case OPENAI -> openAiLLMService;
            case QWEN -> qwenLLMService;
        };
    }
}
