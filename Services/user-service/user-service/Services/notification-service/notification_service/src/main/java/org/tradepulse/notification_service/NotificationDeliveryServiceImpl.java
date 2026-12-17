package org.tradepulse.notification_service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.tradepulse.notification_service.Notification;
import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.NotificationDeliveryService;

@Service
@Slf4j
public class NotificationDeliveryServiceImpl
        implements NotificationDeliveryService {

    @Override
    public void deliver(
            Notification notification
    ) {

        DeliveryChannel channel =
                notification.getChannel();

        switch (channel) {

            case IN_APP -> {

                log.debug(
                        "In-app notification stored: {}",
                        notification.getId()
                );
            }

            case PUSH -> {

                log.info(
                        "Push delivery pending integration: {}",
                        notification.getId()
                );
            }

            case EMAIL -> {

                log.info(
                        "Email delivery pending integration: {}",
                        notification.getId()
                );
            }

            case SMS -> {

                log.info(
                        "SMS delivery pending integration: {}",
                        notification.getId()
                );
            }
        }
    }
}
