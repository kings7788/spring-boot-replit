package com.example.demo.web;

import com.example.demo.messaging.MessageConsumer;
import com.example.demo.messaging.MessageProducer;
import com.example.demo.messaging.SimpleMessageDemo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/messaging")
public class MessageController {
    
    @Autowired
    private MessageProducer messageProducer;
    
    @Autowired
    private MessageConsumer messageConsumer;
    
    @Autowired
    private SimpleMessageDemo simpleMessageDemo;
    
    @GetMapping
    public String messagingPage(Model model) {
        model.addAttribute("title", "RabbitMQ 消息演示");
        model.addAttribute("heading", "RabbitMQ 模擬演示");
        model.addAttribute("processedCount", messageConsumer.getProcessedMessageCount());
        return "messaging"; 
    }
    
    @PostMapping("/send")
    @ResponseBody
    public Map<String, Object> sendMessage(@RequestParam String message) {
        Map<String, Object> response = new HashMap<>();
        try {
            // 嘗試使用 RabbitMQ，如果失敗則使用內存模擬
            try {
                messageProducer.sendMessage(message);
                response.put("success", true);
                response.put("message", "消息已發送到 RabbitMQ");
            } catch (Exception rabbitError) {
                // RabbitMQ 不可用，使用內存模擬
                boolean success = simpleMessageDemo.sendMessage(message);
                if (success) {
                    response.put("success", true);
                    response.put("message", "消息已發送 (內存模擬)");
                } else {
                    throw rabbitError;
                }
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "發送消息失敗: " + e.getMessage());
        }
        return response;
    }
    
    @PostMapping("/send-order")
    @ResponseBody
    public Map<String, Object> sendOrderMessage(
            @RequestParam String orderId,
            @RequestParam String status) {
        Map<String, Object> response = new HashMap<>();
        try {
            // 嘗試使用 RabbitMQ，如果失敗則使用內存模擬
            try {
                messageProducer.sendOrderMessage(orderId, status);
                response.put("success", true);
                response.put("message", "訂單消息已發送到 RabbitMQ");
            } catch (Exception rabbitError) {
                // RabbitMQ 不可用，使用內存模擬
                boolean success = simpleMessageDemo.sendOrderMessage(orderId, status);
                if (success) {
                    response.put("success", true);
                    response.put("message", "訂單消息已發送 (內存模擬)");
                } else {
                    throw rabbitError;
                }
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "發送訂單消息失敗: " + e.getMessage());
        }
        return response;
    }
    
    @GetMapping("/status")
    @ResponseBody
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        
        // 嘗試獲取 RabbitMQ 狀態，否則使用內存模擬狀態
        try {
            int rabbitCount = messageConsumer.getProcessedMessageCount();
            int memoryCount = simpleMessageDemo.getProcessedMessageCount();
            
            status.put("processedMessages", Math.max(rabbitCount, memoryCount));
            status.put("rabbitMQMessages", rabbitCount);
            status.put("memoryMessages", memoryCount);
            status.put("status", "混合模式運行中");
            
        } catch (Exception e) {
            // 只使用內存模擬統計
            Map<String, Object> stats = simpleMessageDemo.getStatistics();
            status.putAll(stats);
        }
        
        return status;
    }
    
    @GetMapping("/history")
    @ResponseBody
    public Map<String, Object> getHistory() {
        Map<String, Object> response = new HashMap<>();
        response.put("history", simpleMessageDemo.getMessageHistory());
        return response;
    }
}