package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.notification.NotificationResponse;
import org.tradepulse.courier_service.service.NotificationService;

import java.util.UUID;

@RestController
@RequestMapping("/couriers/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<Page<NotificationResponse>> getNotifications(
            @RequestParam UUID courierId,
            Pageable pageable) {

        return ResponseEntity.ok(
                notificationService.getNotifications(courierId, pageable));
    }

    @GetMapping("/unread")
    public ResponseEntity<Page<NotificationResponse>> getUnread(
            @RequestParam UUID courierId,
            Pageable pageable) {

        return ResponseEntity.ok(
                notificationService.getUnreadNotifications(courierId, pageable));
    }

    @PatchMapping("/{notificationId}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable UUID notificationId) {

        return ResponseEntity.ok(
                notificationService.markAsRead(notificationId));
    }

    @PatchMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead(
            @RequestParam UUID courierId) {

        notificationService.markAllAsRead(courierId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{notificationId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID notificationId) {

        notificationService.deleteNotification(notificationId);

        return ResponseEntity.noContent().build();
    }

}
