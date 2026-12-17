package org.tradepulse.notification_service;

import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import org.tradepulse.notification_service.Notification;
import org.tradepulse.notification_service.EmailNotificationProvider;

import java.util.UUID;

@Component
@Profile("dev")
@Slf4j
public class LoggingEmailNotificationProvider
        implements EmailNotificationProvider {

    @Override
    public void send(
            Notification notification,
            UUID userId
    ) {

        log.info(
                """
                EMAIL NOTIFICATION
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
