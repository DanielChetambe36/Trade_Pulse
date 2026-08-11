package org.tradepulse.notification_service;

import org.tradepulse.notification_service.NotificationPreference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface NotificationPreferenceRepository
        extends JpaRepository<NotificationPreference, UUID> {

    Optional<NotificationPreference> findByUserId(
            UUID userId
    );

    boolean existsByUserId(
            UUID userId
    );
}
