package org.tradepulse.notification_service;

import java.util.UUID;

public class ToastNotificationNotFoundException
        extends RuntimeException {

    public ToastNotificationNotFoundException(
            UUID toastId
    ) {

        super(
                "Toast notification not found: "
                        + toastId
        );
    }
}
