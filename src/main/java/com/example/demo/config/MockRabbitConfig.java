package com.example.demo.config;

import com.github.fridujo.rabbitmq.mock.MockConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

/**
 * 測試配置：使用 RabbitMQ Mock 而不是真實的 RabbitMQ 服務器
 * 
 * 要使用這個配置，請啟動應用程式時設置 profile 為 "mock"：
 * java -Dspring.profiles.active=mock -jar your-app.jar
 * 
 * 或在 application.yml 中設置：
 * spring.profiles.active: mock
 */
@Configuration
@Profile("mock")
public class MockRabbitConfig {
    
    /**
     * 使用 Mock ConnectionFactory 替代真實的 RabbitMQ 連接
     * 這樣可以在沒有真實 RabbitMQ 服務器的情況下測試消息功能
     */
    @Bean
    @Primary
    public ConnectionFactory connectionFactory() {
        return new MockConnectionFactory();
    }
}