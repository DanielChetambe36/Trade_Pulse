package org.tradepulse.notification_service;

import java.util.UUID;

public class NotificationPreferenceNotFoundException
        extends RuntimeException {

    public NotificationPreferenceNotFoundException(
            UUID userId
    ) {

        super(
                "Notification preferences not found for user: "
                        + userId
        );
    }
}
