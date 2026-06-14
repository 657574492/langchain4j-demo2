package org.example;


import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.AiServices;
import org.example.aiserivce.Assistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiServiceTest {

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testChat(){
        //实际上通过传入Assistant 和 weChatModel
        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
        String answer = assistant.chat("hello 你好");
        System.out.println(answer);
    }

    @Autowired
    private Assistant assistant;

    @Test
    public void testAssistant(){
        String answer = assistant.chat( "hello, 你是哪个大模型");
        System.out.println(answer);
    }


}
