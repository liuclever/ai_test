package com.ai;

import com.ai.service.VolcanoAiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiApplicationTests {
    @Autowired
    private VolcanoAiService volcanoAiService;

    @Test
   public void testAi(){
       String response=volcanoAiService.chat("你好");
        System.out.println(response);
    }


}
