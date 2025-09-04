package com.fabian.auth_test.messaging;

import com.fabian.auth_test.config.KafkaConfig;
import com.fabian.auth_test.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailKafkaListener {

    private final EmailService emailService;
    private static final Logger log = LoggerFactory.getLogger(EmailKafkaListener.class);

    @KafkaListener(topics = KafkaConfig.EMAIL_TOPIC,groupId = "email-group")
    public void listen(String email){
        log.info("Received message to send email to : {}",email);
        emailService.sendLoginNotificationEmail(email);

    }
}
