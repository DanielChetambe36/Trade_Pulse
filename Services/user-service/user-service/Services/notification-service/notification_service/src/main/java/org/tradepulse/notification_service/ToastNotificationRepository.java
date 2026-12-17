package org.tradepulse.notification_service;

import org.tradepulse.notification_service.ToastNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ToastNotificationRepository
        extends JpaRepository<ToastNotification, UUID> {

    /*
     * ============================================================
     * User toast queue
     * ============================================================
     */

    List<ToastNotification>
    findByUserIdAndAcknowledgedFalseOrderByCreatedAtAsc(
            UUID userId
    );


    Optional<ToastNotification>
    findByIdAndUserId(
            UUID id,
            UUID userId
    );


    /*
     * ============================================================
     * Expiration
     * ============================================================
     */

    @Query("""
        SELECT t
        FROM ToastNotification t
        WHERE t.userId = :userId
          AND t.acknowledged = false
          AND (
                t.expiresAt IS NULL
                OR t.expiresAt > :now
              )
        ORDER BY t.createdAt ASC
        """)
    List<ToastNotification> findActiveToasts(
            @Param("userId") UUID userId,
            @Param("now") Instant now
    );


    /*
     * ============================================================
     * Acknowledgement
     * ============================================================
     */

    @Modifying
    @Query("""
        UPDATE ToastNotification t
        SET t.acknowledged = true,
            t.acknowledgedAt = :acknowledgedAt
        WHERE t.id = :toastId
          AND t.userId = :userId
        """)
    int acknowledge(
            @Param("toastId") UUID toastId,
            @Param("userId") UUID userId,
            @Param("acknowledgedAt") Instant acknowledgedAt
    );
}
