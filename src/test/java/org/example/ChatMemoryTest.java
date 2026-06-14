package org.example;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.AiServices;
import org.example.aiserivce.Assistant;
import org.example.chatmemory.SeparateAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

@SpringBootTest
public class ChatMemoryTest {

    @Autowired
    private Assistant assistant;

    @Test
    public void chatMemory(){
        String answer2 = assistant.chat(  "我是谁? ");
        System.out.println(answer2);
    }

    @Autowired
    private QwenChatModel qwenChatModel;
    @Test
    public void chatMemory2(){
        //构建第一次会话大模
        UserMessage userMessage1 = UserMessage.userMessage("我是玄参");
        ChatResponse chat = qwenChatModel.chat(userMessage1);
        AiMessage aiMessage = chat.aiMessage();
        System.out.println(aiMessage.text());

        //构建第二次会话
        UserMessage userMessage2 = UserMessage.userMessage("你知道我是谁吗? ");
        ChatResponse chat2 = qwenChatModel.chat(Arrays.asList(userMessage1,aiMessage,userMessage2));
        AiMessage aiMessage2= chat2.aiMessage();
        System.out.println(aiMessage2.text());
    }


    @Test
    public void chatMemory3(){
       //创建chatmemory
        MessageWindowChatMemory messageWindowChatMemory = MessageWindowChatMemory.withMaxMessages (10);
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(qwenChatModel)
                .chatMemory (messageWindowChatMemory).build();
        String answer = assistant.chat("我是玄参");
        System.out.println(answer);
        String answer2 = assistant.chat( "你知道我是谁吗?");
        System.out.println(answer2);
    }

    @Test
    public void chatMemory4(){
        String answer = assistant.chat( "我是玄参");
        System.out.println(answer);
        String answer2 = assistant.chat( "你知道我是谁吗? ");
        System.out.println(answer2);
    }

    @Autowired
    SeparateAssistant separateAssistant;
    @Test
    public void chatMemory5(){
        String answer = separateAssistant.chat(1,"我是玄参");
        System.out.println(answer);
        String answer2 = separateAssistant.chat( 1, "你道我是谁吗? ");
        System.out.println(answer2);
        String answer3 = separateAssistant.chat(  2,  "你知道我是谁吗? ");
        System.out.println(answer3);
    }
}
