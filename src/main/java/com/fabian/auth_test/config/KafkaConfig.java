package com.fabian.auth_test.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Kafka topics must exist before you can publish or consume messages.
 *
 * You could create the topic manually using Kafka CLI tools,
 * but this config ensures the topic is automatically created by Spring Boot when your app runs.
 *
 * It makes your application self-contained — no manual Kafka setup needed.
 */

@Configuration
public class KafkaConfig {

    public static final String EMAIL_TOPIC = "email-notification-topic";

    @Bean
    public NewTopic emailTopic(){
        return new NewTopic(EMAIL_TOPIC,1,(short)1);
    }

}
