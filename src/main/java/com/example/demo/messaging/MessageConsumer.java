package com.example.demo.messaging;

import com.example.demo.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MessageConsumer {
    
    private static final Logger logger = LoggerFactory.getLogger(MessageConsumer.class);
    private final AtomicInteger messageCount = new AtomicInteger(0);
    
    @RabbitListener(queues = RabbitConfig.DEMO_QUEUE)
    public void handleMessage(Map<String, Object> message) {
        try {
            int count = messageCount.incrementAndGet();
            
            logger.info("=== 接收到第 {} 個消息 ===", count);
            logger.info("消息內容: {}", message.get("content"));
            logger.info("發送時間: {}", message.get("timestamp"));
            logger.info("發送者: {}", message.get("sender"));
            
            // 模擬處理時間
            Thread.sleep(1000);
            
            logger.info("消息處理完成 (消息 #{})", count);
            
        } catch (Exception e) {
            logger.error("處理消息時發生錯誤: {}", e.getMessage(), e);
        }
    }
    
    @RabbitListener(queues = RabbitConfig.DEMO_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void handleOrderMessage(Map<String, Object> orderMessage) {
        try {
            String type = (String) orderMessage.get("type");
            if ("ORDER_UPDATE".equals(type)) {
                logger.info("=== 處理訂單更新 ===");
                logger.info("訂單ID: {}", orderMessage.get("orderId"));
                logger.info("狀態: {}", orderMessage.get("status"));
                logger.info("時間: {}", orderMessage.get("timestamp"));
                
                // 這裡可以添加訂單處理邏輯
                // 例如：更新數據庫、發送通知等
                
                logger.info("訂單處理完成");
            }
        } catch (Exception e) {
            logger.error("處理訂單消息時發生錯誤: {}", e.getMessage(), e);
        }
    }
    
    public int getProcessedMessageCount() {
        return messageCount.get();
    }
}