package org.tradepulse.notification_service;


import org.springframework.data.jpa.repository.JpaRepository;

import org.tradepulse.notification_service.ProcessedEvent;

import java.util.UUID;

public interface ProcessedEventRepository
        extends JpaRepository<ProcessedEvent, UUID> {

    boolean existsByEventId(UUID eventId);
}
