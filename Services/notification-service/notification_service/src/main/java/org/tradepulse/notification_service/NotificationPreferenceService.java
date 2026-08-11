package org.tradepulse.notification_service;

import org.tradepulse.notification_service.NotificationPreferencesRequest;
import org.tradepulse.notification_service.NotificationPreferencesResponse;

import java.util.UUID;

public interface NotificationPreferenceService {

    NotificationPreferencesResponse getPreferences(
            UUID userId
    );

    NotificationPreferencesResponse updatePreferences(
            UUID userId,
            NotificationPreferencesRequest request
    );

    boolean isCategoryEnabled(
            UUID userId,
            String category
    );
}
