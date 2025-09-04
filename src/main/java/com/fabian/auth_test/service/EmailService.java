package com.fabian.auth_test.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    public void sendLoginNotificationEmail(String toEmail){
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("no-reply@tradingplatform.com");
            message.setTo(toEmail);
            message.setSubject("Successful Login Notification");
            message.setText("Hello! You have successfully logged in to your trading platform account.");
            mailSender.send(message);
            log.info("Login notification email sent to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send login notification email to {}: {}", toEmail, e.getMessage());
        }
    }
}
