package org.tradepulse.notification_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.tradepulse.notification_service.NotificationResponse;
import org.tradepulse.notification_service.NotificationStatisticsResponse;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;


    /*
     * ============================================================
     * Notifications
     * ============================================================
     */

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getNotifications(
            @RequestAttribute("userId") UUID userId
    ) {

        return ResponseEntity.ok(
                notificationService.getNotifications(userId)
        );
    }


    @GetMapping("/unread")
    public ResponseEntity<List<NotificationResponse>> getUnreadNotifications(
            @RequestAttribute("userId") UUID userId
    ) {

        return ResponseEntity.ok(
                notificationService.getUnreadNotifications(userId)
        );
    }


    @GetMapping("/{notificationId}")
    public ResponseEntity<NotificationResponse> getNotificationById(
            @RequestAttribute("userId") UUID userId,
            @PathVariable UUID notificationId
    ) {

        return ResponseEntity.ok(
                notificationService.getNotificationById(
                        userId,
                        notificationId
                )
        );
    }


    /*
     * ============================================================
     * Read Status
     * ============================================================
     */

    @PostMapping("/{notificationId}/read")
    public ResponseEntity<Void> markAsRead(
            @RequestAttribute("userId") UUID userId,
            @PathVariable UUID notificationId
    ) {

        notificationService.markAsRead(
                userId,
                notificationId
        );

        return ResponseEntity.noContent().build();
    }


    @PostMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead(
            @RequestAttribute("userId") UUID userId
    ) {

        notificationService.markAllAsRead(userId);

        return ResponseEntity.noContent().build();
    }


    /*
     * ============================================================
     * Delete
     * ============================================================
     */

    @DeleteMapping("/{notificationId}")
    public ResponseEntity<Void> deleteNotification(
            @RequestAttribute("userId") UUID userId,
            @PathVariable UUID notificationId
    ) {

        notificationService.deleteNotification(
                userId,
                notificationId
        );

        return ResponseEntity.noContent().build();
    }


    @DeleteMapping
    public ResponseEntity<Void> deleteAllNotifications(
            @RequestAttribute("userId") UUID userId
    ) {

        notificationService.deleteAllNotifications(userId);

        return ResponseEntity.noContent().build();
    }


    /*
     * ============================================================
     * Category
     * ============================================================
     */

    @GetMapping("/category/{category}")
    public ResponseEntity<List<NotificationResponse>>
    getNotificationsByCategory(
            @RequestAttribute("userId") UUID userId,
            @PathVariable NotificationCategory category
    ) {

        return ResponseEntity.ok(
                notificationService.getNotificationsByCategory(
                        userId,
                        category
                )
        );
    }


    /*
     * ============================================================
     * Search
     * ============================================================
     */

    @GetMapping("/search")
    public ResponseEntity<List<NotificationResponse>>
    searchNotifications(
            @RequestAttribute("userId") UUID userId,
            @RequestParam("query") String query
    ) {

        return ResponseEntity.ok(
                notificationService.searchNotifications(
                        userId,
                        query
                )
        );
    }


    /*
     * ============================================================
     * Statistics
     * ============================================================
     */

    @GetMapping("/statistics")
    public ResponseEntity<NotificationStatisticsResponse>
    getStatistics(
            @RequestAttribute("userId") UUID userId
    ) {

        return ResponseEntity.ok(
                notificationService.getStatistics(userId)
        );
    }
}
