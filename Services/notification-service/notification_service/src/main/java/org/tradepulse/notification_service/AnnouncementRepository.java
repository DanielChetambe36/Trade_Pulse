package org.tradepulse.notification_service;

import org.tradepulse.notification_service.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface AnnouncementRepository
        extends JpaRepository<Announcement, UUID> {

    List<Announcement> findByActiveTrueOrderByCreatedAtDesc();


    @Query("""
        SELECT a
        FROM Announcement a
        WHERE a.active = true
          AND (a.startsAt IS NULL OR a.startsAt <= :now)
          AND (a.endsAt IS NULL OR a.endsAt >= :now)
        ORDER BY a.createdAt DESC
        """)
    List<Announcement> findCurrentlyActive(
            Instant now
    );
}
