package org.tradepulse.notification_service;

import org.tradepulse.notification_service.Notification;
import org.tradepulse.notification_service.NotificationCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NotificationRepository
        extends JpaRepository<Notification, UUID> {

    /*
     * ============================================================
     * Basic retrieval
     * ============================================================
     */

    List<Notification> findByUserIdOrderByCreatedAtDesc(
            UUID userId
    );

    Optional<Notification> findByIdAndUserId(
            UUID id,
            UUID userId
    );

    boolean existsBySourceEventId(
            UUID sourceEventId
    );

    Optional<Notification> findBySourceEventId(
            UUID sourceEventId
    );


    /*
     * ============================================================
     * Unread notifications
     * ============================================================
     */

    List<Notification> findByUserIdAndReadFalseOrderByCreatedAtDesc(
            UUID userId
    );


    long countByUserIdAndReadFalse(
            UUID userId
    );


    /*
     * ============================================================
     * Category
     * ============================================================
     */

    List<Notification> findByUserIdAndCategoryOrderByCreatedAtDesc(
            UUID userId,
            NotificationCategory category
    );


    /*
     * ============================================================
     * Search
     * ============================================================
     */

    @Query("""
        SELECT n
        FROM Notification n
        WHERE n.userId = :userId
          AND (
                LOWER(n.title) LIKE LOWER(CONCAT('%', :query, '%'))
                OR
                LOWER(n.message) LIKE LOWER(CONCAT('%', :query, '%'))
              )
        ORDER BY n.createdAt DESC
        """)
    List<Notification> searchByUserId(
            @Param("userId") UUID userId,
            @Param("query") String query
    );


    /*
     * ============================================================
     * Read status
     * ============================================================
     */

    @Modifying
    @Query("""
        UPDATE Notification n
        SET n.read = true,
            n.readAt = :readAt,
            n.updatedAt = :readAt
        WHERE n.id = :notificationId
          AND n.userId = :userId
        """)
    int markAsRead(
            @Param("notificationId") UUID notificationId,
            @Param("userId") UUID userId,
            @Param("readAt") Instant readAt
    );


    @Modifying
    @Query("""
        UPDATE Notification n
        SET n.read = true,
            n.readAt = :readAt,
            n.updatedAt = :readAt
        WHERE n.userId = :userId
          AND n.read = false
        """)
    int markAllAsRead(
            @Param("userId") UUID userId,
            @Param("readAt") Instant readAt
    );


    /*
     * ============================================================
     * Delete
     * ============================================================
     */

    @Modifying
    @Query("""
        DELETE FROM Notification n
        WHERE n.id = :notificationId
          AND n.userId = :userId
        """)
    int deleteByIdAndUserId(
            @Param("notificationId") UUID notificationId,
            @Param("userId") UUID userId
    );


    @Modifying
    @Query("""
        DELETE FROM Notification n
        WHERE n.userId = :userId
        """)
    int deleteAllByUserId(
            @Param("userId") UUID userId
    );


    /*
     * ============================================================
     * Statistics
     * ============================================================
     */

    long countByUserId(
            UUID userId
    );

    long countByUserIdAndReadTrue(
            UUID userId
    );

    @Query("""
        SELECT COUNT(n)
        FROM Notification n
        WHERE n.userId = :userId
          AND n.createdAt >= :start
        """)
    long countCreatedSince(
            @Param("userId") UUID userId,
            @Param("start") Instant start
    );
}
