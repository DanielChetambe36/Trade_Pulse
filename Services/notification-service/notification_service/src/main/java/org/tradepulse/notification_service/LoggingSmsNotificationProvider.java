package org.tradepulse.notification_service;

import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import org.tradepulse.notificationservice.entity.Notification;
import org.tradepulse.notificationservice.provider.SmsNotificationProvider;

import java.util.UUID;

@Component
@Profile("dev")
@Slf4j
public class LoggingSmsNotificationProvider
        implements SmsNotificationProvider {

    @Override
    public void send(
            Notification notification,
            UUID userId
    ) {

        log.info(
                """
                SMS NOTIFICATION
                notificationId={}
                userId={}
                title={}
                message={}
                """,
                notification.getId(),
                userId,
                notification.getTitle(),
                notification.getMessage()
        );
    }
}
