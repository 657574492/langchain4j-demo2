package org.example.factory.service;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QwenLLMService implements LLMService {

    @Autowired
    private QwenChatModel qwenChatModel;

    @Override
    public String chat(String prompt) {
        return qwenChatModel.chat(prompt);
    }
}
