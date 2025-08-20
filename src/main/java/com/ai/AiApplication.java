package com.ai;

import com.ai.config.VolcanoAiProperties;
import com.volcengine.ark.runtime.service.ArkService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@SpringBootApplication
public class AiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiApplication.class, args);
    }

    /**
     * 火山引擎AI配置类
     * 企业级开发规范：
     * 1. 配置类职责单一，只负责Bean的创建和配置
     * 2. 使用构造器注入，保证依赖的不可变性
     * 3. 添加详细的日志记录

     */
    @Configuration
    @RequiredArgsConstructor
    @Slf4j
    public static class VolcanoAiconfig {
        //
        private final VolcanoAiProperties properties;

        /**
         * 创建火山引擎AI服务Bean
         * @return
         */

        public ArkService arkService(){
            log.info("初始化火山引擎");
            log.info("配置信息：区域{],端点{],模型{}",properties.getRegion(),properties.getEndpoint(),properties.getModel().getChat());

            try{
                ArkService service = ArkService.builder()
                        .apiKey(properties.getAccessKey())
                        .baseUrl(properties.getEndpoint())
                        //Duration.ofMillis()方法将毫秒转换为秒
                        .timeout(Duration.ofMillis(properties.getTimeout().getConnection()))
                        .build();
                log.info("火山引擎初始化成功");
                return service;

            }catch (Exception e){
                log.error("初始化火山引擎失败",e);
                throw new RuntimeException("火山引擎初始化失败",e);
            }
        }
    }
}
