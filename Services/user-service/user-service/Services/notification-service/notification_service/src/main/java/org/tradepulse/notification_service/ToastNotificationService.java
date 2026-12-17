package org.tradepulse.notification_service;

import org.tradepulse.notification_service.ToastNotificationResponse;

import java.util.UUID;

public interface ToastNotificationService {

    void acknowledgeToast(
            UUID userId,
            UUID toastId
    );
}
