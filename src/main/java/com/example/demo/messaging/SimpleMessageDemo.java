package com.example.demo.messaging;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 簡單的消息演示服務
 * 在沒有真實 RabbitMQ 連接時，使用內存模擬消息處理
 */
@Service
public class SimpleMessageDemo {
    
    private final AtomicInteger messageCounter = new AtomicInteger(0);
    private final Map<String, Object> messageStorage = new ConcurrentHashMap<>();
    private final List<String> messageHistory = new ArrayList<>();
    
    /**
     * 模擬發送消息
     */
    public boolean sendMessage(String content) {
        try {
            int messageId = messageCounter.incrementAndGet();
            String timestamp = LocalDateTime.now().toString();
            
            Map<String, Object> message = new ConcurrentHashMap<>();
            message.put("id", messageId);
            message.put("content", content);
            message.put("timestamp", timestamp);
            message.put("status", "SENT");
            
            messageStorage.put("message_" + messageId, message);
            messageHistory.add(String.format("[%s] 消息 #%d: %s", timestamp, messageId, content));
            
            // 模擬處理延遲
            processMessageAsync(messageId);
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 模擬發送訂單消息
     */
    public boolean sendOrderMessage(String orderId, String status) {
        try {
            int messageId = messageCounter.incrementAndGet();
            String timestamp = LocalDateTime.now().toString();
            
            Map<String, Object> orderMessage = new ConcurrentHashMap<>();
            orderMessage.put("id", messageId);
            orderMessage.put("orderId", orderId);
            orderMessage.put("status", status);
            orderMessage.put("timestamp", timestamp);
            orderMessage.put("type", "ORDER_UPDATE");
            
            messageStorage.put("order_" + messageId, orderMessage);
            messageHistory.add(String.format("[%s] 訂單更新 #%d: %s -> %s", 
                timestamp, messageId, orderId, status));
            
            // 模擬處理延遲
            processOrderAsync(messageId, orderId, status);
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 模擬異步消息處理
     */
    private void processMessageAsync(int messageId) {
        new Thread(() -> {
            try {
                // 模擬處理時間
                Thread.sleep(1000);
                
                String timestamp = LocalDateTime.now().toString();
                messageHistory.add(String.format("[%s] ✅ 消息 #%d 處理完成", timestamp, messageId));
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
    
    /**
     * 模擬異步訂單處理
     */
    private void processOrderAsync(int messageId, String orderId, String status) {
        new Thread(() -> {
            try {
                // 模擬處理時間
                Thread.sleep(1500);
                
                String timestamp = LocalDateTime.now().toString();
                messageHistory.add(String.format("[%s] ✅ 訂單 %s 狀態更新為 %s (消息 #%d)", 
                    timestamp, orderId, status, messageId));
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
    
    /**
     * 獲取已處理的消息數量
     */
    public int getProcessedMessageCount() {
        return messageCounter.get();
    }
    
    /**
     * 獲取消息歷史記錄
     */
    public List<String> getMessageHistory() {
        return new ArrayList<>(messageHistory);
    }
    
    /**
     * 獲取消息統計
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new ConcurrentHashMap<>();
        stats.put("totalMessages", messageCounter.get());
        stats.put("storedMessages", messageStorage.size());
        stats.put("historyEntries", messageHistory.size());
        stats.put("status", "運行中 (內存模擬)");
        return stats;
    }
    
    /**
     * 清除消息歷史
     */
    public void clearHistory() {
        messageHistory.clear();
    }
}