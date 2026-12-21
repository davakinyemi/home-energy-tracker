package com.davak.alertservice.service;

import com.davak.kafka.event.AlertEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlertService {

    private final EmailService emailService;

    @KafkaListener(topics = "energy-alerts", groupId = "alert-service")
    public void energyUsageAlertEvent(AlertEvent alertEvent) {
        log.info("Received alert event: {}", alertEvent);

        // send email alert
        final String subject = "Energy Usage Alert for User "
                + alertEvent.userId();
        final String message = "Alert: " + alertEvent.message() +
                "\nThreshold: " + alertEvent.threshold() +
                "\nEnergy Consumed: " + alertEvent.energyConsumed();
        emailService.sendEmail(alertEvent.email(),
                subject,
                message,
                alertEvent.userId());
    }
}
