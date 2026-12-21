package com.davak.alertservice.service;

import com.davak.alertservice.entity.Alert;
import com.davak.alertservice.repository.AlertRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final AlertRepository alertRepository;

    public void sendEmail(
            String to,
            String subject,
            String body,
            UUID userId
    ) {
        log.info("Sending email to {}, subject {}", to, subject);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setFrom("noreply@davak.com");
        message.setSubject(subject);
        message.setText(body);

        try {
            mailSender.send(message);
            final Alert alertSent = Alert.builder()
                    .userId(userId)
                    .createdAt(LocalDateTime.now())
                    .sent(true)
                    .build();
            alertRepository.saveAndFlush(alertSent);
        } catch (MailException e) {
            log.error("Failed to send email to {}", to, e);
            final Alert alertSent = Alert.builder()
                    .userId(userId)
                    .createdAt(LocalDateTime.now())
                    .sent(false)
                    .build();
            alertRepository.saveAndFlush(alertSent);
            return;
        }

        log.info("Email sent to {}", to);

    }
}
