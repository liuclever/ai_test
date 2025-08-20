package com.ai.config;

import com.volcengine.ark.runtime.service.ArkService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * 火山引擎AI配置类
 * 企业级开发规范：
 * 1. 配置类职责单一，只负责Bean的创建和配置
 * 2. 使用构造器注入，保证依赖的不可变性
 * 3. 添加详细的日志记录
 *
 * @author 你的名字
 * @since 2024-01-01
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class VolcanoAiConfig {

    private final VolcanoAiProperties volcanoAiProperties;

    /**
     * 创建火山引擎AI服务Bean
     *
     * @return ArkService实例
     */
    @Bean
    public ArkService arkService() {
        log.info("正在初始化火山引擎AI服务...");
        log.debug("配置信息 - 区域: {}, 端点: {}, 模型: {}",
                volcanoAiProperties.getRegion(),
                volcanoAiProperties.getEndpoint(),
                volcanoAiProperties.getModel().getChat());

        try {
            ArkService service = ArkService.builder()
                    .apiKey(volcanoAiProperties.getAccessKey())
                    .baseUrl(volcanoAiProperties.getEndpoint())
                    .timeout(Duration.ofMillis(volcanoAiProperties.getTimeout().getConnection()))
                    .build();

            log.info("火山引擎AI服务初始化成功");
            return service;
        } catch (Exception e) {
            log.error("火山引擎AI服务初始化失败", e);
            throw new RuntimeException("火山引擎AI服务初始化失败", e);
        }
    }
}