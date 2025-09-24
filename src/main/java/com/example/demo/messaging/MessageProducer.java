package com.example.demo.messaging;

import com.example.demo.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class MessageProducer {
    
    private static final Logger logger = LoggerFactory.getLogger(MessageProducer.class);
    
    @Autowired
    private RabbitTemplate rabbitTemplate;
    
    public void sendMessage(String message) {
        try {
            Map<String, Object> messageBody = new HashMap<>();
            messageBody.put("content", message);
            messageBody.put("timestamp", LocalDateTime.now().toString());
            messageBody.put("sender", "Spring Boot Demo");
            
            rabbitTemplate.convertAndSend(
                RabbitConfig.DEMO_EXCHANGE,
                RabbitConfig.DEMO_ROUTING_KEY,
                messageBody
            );
            
            logger.info("已發送消息到 RabbitMQ: {}", message);
            
        } catch (Exception e) {
            logger.error("發送消息時發生錯誤: {}", e.getMessage(), e);
        }
    }
    
    public void sendOrderMessage(String orderId, String status) {
        try {
            Map<String, Object> orderMessage = new HashMap<>();
            orderMessage.put("orderId", orderId);
            orderMessage.put("status", status);
            orderMessage.put("timestamp", LocalDateTime.now().toString());
            orderMessage.put("type", "ORDER_UPDATE");
            
            rabbitTemplate.convertAndSend(
                RabbitConfig.DEMO_EXCHANGE,
                "order." + status.toLowerCase(),
                orderMessage
            );
            
            logger.info("已發送訂單消息: 訂單ID={}, 狀態={}", orderId, status);
            
        } catch (Exception e) {
            logger.error("發送訂單消息時發生錯誤: {}", e.getMessage(), e);
        }
    }
}