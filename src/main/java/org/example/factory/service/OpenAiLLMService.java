package org.example.factory.service;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OpenAiLLMService implements LLMService {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Override
    public String chat(String prompt) {
        return openAiChatModel.chat(prompt);
    }
}
