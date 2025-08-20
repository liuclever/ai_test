package com.ai.controller;

import com.ai.service.VolcanoAiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.Map;

/**
 * AI控制器
 * 企业级开发规范：
 * 1. 控制器只负责HTTP请求处理
 * 2. 统一返回格式
 * 3. 参数校验
 * 4. 异常处理
 * 
 * @author 你的名字
 * @since 2024-01-01
 */
@Slf4j
@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
@Validated
public class AiController {
    
    private final VolcanoAiService volcanoAiService;
    
    /**
     * 连接测试接口
     * 
     * @return 测试结果
     */
    @GetMapping("/test")
    public ResponseEntity<Map<String, Object>> testConnection() {
        log.info("收到连接测试请求");
        
        Map<String, Object> result = new HashMap<>();
        
        try {
            Boolean connected = volcanoAiService.testConnect();
            result.put("success", connected);
            result.put("message", connected ? "连接成功" : "连接失败");
            result.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.error("连接测试异常", e);
            result.put("success", false);
            result.put("message", "连接异常: " + e.getMessage());
            result.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.status(500).body(result);
        }
    }
    
    /**
     * 聊天接口
     * 
     * @param request 包含消息的请求体
     * @return AI回复
     */
    @PostMapping("/chat")
    public ResponseEntity<Map<String, Object>> chat(@RequestBody Map<String, String> request) {
        
        log.info("收到聊天请求");
        
        Map<String, Object> result = new HashMap<>();
        
        try {
            String message = request.get("message");
            if (message == null || message.trim().isEmpty()) {
                result.put("success", false);
                result.put("message", "消息不能为空");
                result.put("timestamp", System.currentTimeMillis());
                return ResponseEntity.badRequest().body(result);
            }
            
            String response = volcanoAiService.chat(message);
            result.put("success", true);
            result.put("data", response);
            result.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.error("聊天请求处理异常", e);
            result.put("success", false);
            result.put("message", "处理失败: " + e.getMessage());
            result.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.status(500).body(result);
        }
    }
}
