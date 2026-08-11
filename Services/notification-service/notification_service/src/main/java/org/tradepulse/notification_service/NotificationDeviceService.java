package org.tradepulse.notification_service;

import org.tradepulse.notification_service.RegisterDeviceRequest;
import org.tradepulse.notification_service.NotificationDeviceResponse;

import java.util.List;
import java.util.UUID;

public interface NotificationDeviceService {

    NotificationDeviceResponse registerDevice(
            UUID userId,
            RegisterDeviceRequest request
    );

    void unregisterDevice(
            UUID userId,
            String deviceToken
    );

    List<NotificationDeviceResponse> getUserDevices(
            UUID userId
    );
}
