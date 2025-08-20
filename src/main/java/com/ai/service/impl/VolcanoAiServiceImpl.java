package com.ai.service.impl;

import com.ai.config.VolcanoAiProperties;
import com.ai.service.VolcanoAiService;
import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import com.volcengine.ark.runtime.service.ArkService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class VolcanoAiServiceImpl implements VolcanoAiService {

    @Autowired
    private ArkService arkService;
    @Autowired
    private VolcanoAiProperties properties;

    /**
     * 发送聊天信息
     * @Param message 聊天信息
     * @return AI回复
     */

    public String chat(String message){
        log.info("发送聊天信息：{}",message);

        try{
            //1.构造聊天信息
            ChatMessage chatMessage=ChatMessage.builder()
                    //role:角色，USER表示用户，SYSTEM表示系统
                    .role(ChatMessageRole.USER)
                    .content(message)
                    .build();
            //2.构造请求
            ChatCompletionRequest request=ChatCompletionRequest.builder()
                    .model(properties.getModel().getChat())
                    //List.of将单个 chatMessage 对象封装到一个不可变的 List 集合中
                    .messages(List.of(chatMessage))
                    //最大生成token数
                    .maxTokens(1000)
                    //生成token的步长,步长越小，生成的回复越详细
                    .temperature(0.7)
                    .build();
            log.info("发送请求参数：{}",request);

            //发送请求，并获取相应
            //var 是 Java 10 引入的局部变量类型推断关键字，编译器会根据右侧的返回值自动推断 response 的类型
            var response=arkService.createChatCompletion(request);

            /**
             * response                  // 整个响应对象
             * └── choices               // 回答选项列表（通常只有一个选项）
             *     └── 0                 // 第一个（也是最可能的）回答
             *         └── message       // 该回答对应的消息对象
             *             └── content   // 消息的具体文本内容（即模型的回答）
             */

            //如果响应不为空
            if (response.getChoices()!=null&& !response.getChoices().isEmpty()){
                //取出文本
                String aiResponse=(String) response.getChoices().get(0).getMessage().getContent();
                log.info("ai响应成功，信息为{}",aiResponse);
                return aiResponse;
            }else{
            log.error("ai响应失败，信息为{}",response);
            return "抱歉我无法回答你的问题";
            }


        }catch (Exception e){
            log.error("发送聊天信息失败：{}",e.getMessage());
        }
        return null;
    }

    /**
     * 测试连接
     */
    public Boolean testConnect(){
        log.info("测试连接");
        try{
            String testResponse=chat("你好");
            boolean success = testResponse != null && !testResponse.trim().isEmpty();
            log.info("连接测试结果: {}", success ? "成功" : "失败");
            return success;
        }catch (Exception e){
            log.error("测试连接失败：{}",e.getMessage());
            return false;
        }

    }


}
