package com.ai.config;

import ch.qos.logback.core.model.Model;

import io.netty.util.Timeout;
import lombok.Data;

import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


/**
 * 火山引擎AI配置属性类
 * 企业级开发规范：
 * 1. 使用@ConfigurationProperties注解绑定配置
 * 2. 配置类单独管理，便于维护
 * 3. 使用Lombok减少样板代码
 **/

@Data
@Component
@ConfigurationProperties(prefix = "volcano.ai")
public class VolcanoAiProperties {

    //访问密钥
    private String accessKey;
    //密码密钥
    private String secretKey;
    //区域
    private String region;
    //端点
    private String endpoint;
    //模型,new一个对象，避免造成 空指针
    private Model model= new Model();
    //超时
    private Timeout timeout;

    @Data
    public static class Model{
        //聊天模型
        private String chat;
    }
    @Data
    public static class Timeout{
        //连接超时
        private int connection;
        //读取超时
        private int read;
    }




}
