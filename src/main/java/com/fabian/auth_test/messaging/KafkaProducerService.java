package com.fabian.auth_test.messaging;

import com.fabian.auth_test.config.KafkaConfig;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String,String> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);

    public void sendEmailNotification(String email) {
        log.info("Sending email notification message for user : {}",email);
        kafkaTemplate.send(KafkaConfig.EMAIL_TOPIC,email);

    }
}
