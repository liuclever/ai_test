package com.ai.service;

/**
 * 火山引擎AI服务接口
 * 企业级开发规范：
 * 1. 服务层使用接口定义契约
 * 2. 便于Mock测试和扩展
 * 3. 遵循面向接口编程原则
 * 
 * @author 你的名字
 * @since 2024-01-01
 */
public interface VolcanoAiService {

    /**
     * 发送聊天消息
     * @param message 用户消息
     * @return AI回复
     */
    String chat(String message);
    
    /**
     * 测试连接
     * @return 连接是否成功
     */
    Boolean testConnect();
}
