package org.example;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.community.model.dashscope.WanxImageModel;
import dev.langchain4j.data.image.Image;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.Response;
import org.example.factory.LLMFactory;
import org.example.factory.service.LLMService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LLMTest {

    @Test
    public void helloWorld(){
        OpenAiChatModel model = OpenAiChatModel.builder()
                .baseUrl("http://langchain4j.dev/demo/openai/v1").modelName("gpt-4o-mini").build();
        String answer = model.chat( "你是谁");
        System.out.println(answer);
    }

    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Test
    public void testSpringBoot(){
        String answer = openAiChatModel.chat( "你是谁？");
        System.out.println(answer);
    }

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testDashScope(){
        String chat = qwenChatModel.chat("你是谁? ");
        System.out.println("testDashScope: "+chat);
    }

    @Test
    public void testDashScopeWanx() {
        WanxImageModel wanxImageModel = WanxImageModel.builder()
                .modelName("wanx2.1-t2i-plus")
                .apiKey("sk-ws-H.REDERIE.QIkm.MEQCIFWoRnXDuiHOj3uDSEuzI9EmwvGFvKKYCh3B0Ff1O2ewAiAnoA-F7BXIHkcAUmDMUQlJme8obNDU6A_w8WHF4M1MjA")
                .build();
        Response<Image> response = wanxImageModel.generate("美女");
        System.out.println(response.content().url());
    }

    @Autowired
    private LLMFactory llmFactory;

    @Test
    public void testOpenAiFactory () {
        LLMService llmService = llmFactory.createLLMService(LLMFactory.modelType.OPENAI);
        String chat = llmService.chat("你是谁?");
        System.out.println("testOpenAiFactory(): " + chat);
    }

    @Test
    public void  testQwenFactory() {
        LLMService llmService = llmFactory.createLLMService(LLMFactory.modelType.QWEN);
        String chat = llmService.chat("你是谁?");
        System.out.println("testQwenFactory(): " + chat);
    }
}
