package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.CreateNotificationRequest;
import org.tradepulse.notification_service.NotificationResponse;
import org.tradepulse.notification_service.NotificationStatisticsResponse;
import org.tradepulse.notification_service.Notification;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationNotFoundException;
import org.tradepulse.notification_service.NotificationMapper;
import org.tradepulse.notification_service.NotificationRepository;
import org.tradepulse.notification_service.NotificationService;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NotificationServiceImpl
        implements NotificationService {

    private final NotificationRepository notificationRepository;

    private final NotificationMapper notificationMapper;

    private final NotificationDeliveryCreationService
            deliveryCreationService;


    @Override
    public List<NotificationResponse> getNotifications(
            UUID userId
    ) {

        return notificationRepository
                .findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }


    @Override
    public List<NotificationResponse> getUnreadNotifications(
            UUID userId
    ) {

        return notificationRepository
                .findByUserIdAndReadFalseOrderByCreatedAtDesc(userId)
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }


    @Override
    public NotificationResponse getNotificationById(
            UUID userId,
            UUID notificationId
    ) {

        Notification notification =
                notificationRepository
                        .findByIdAndUserId(
                                notificationId,
                                userId
                        )
                        .orElseThrow(
                                () -> new NotificationNotFoundException(
                                        notificationId
                                )
                        );

        return notificationMapper.toResponse(notification);
    }


    @Override
    @Transactional
    public void markAsRead(
            UUID userId,
            UUID notificationId
    ) {

        Instant now = Instant.now();

        int updated =
                notificationRepository.markAsRead(
                        notificationId,
                        userId,
                        now
                );

        if (updated == 0) {
            throw new NotificationNotFoundException(
                    notificationId
            );
        }
    }


    @Override
    @Transactional
    public void markAllAsRead(
            UUID userId
    ) {

        notificationRepository.markAllAsRead(
                userId,
                Instant.now()
        );
    }


    @Override
    @Transactional
    public void deleteNotification(
            UUID userId,
            UUID notificationId
    ) {

        int deleted =
                notificationRepository.deleteByIdAndUserId(
                        notificationId,
                        userId
                );

        if (deleted == 0) {
            throw new NotificationNotFoundException(
                    notificationId
            );
        }
    }


    @Override
    @Transactional
    public void deleteAllNotifications(
            UUID userId
    ) {

        notificationRepository.deleteAllByUserId(userId);
    }


    @Override
    public List<NotificationResponse> getNotificationsByCategory(
            UUID userId,
            NotificationCategory category
    ) {

        return notificationRepository
                .findByUserIdAndCategoryOrderByCreatedAtDesc(
                        userId,
                        category
                )
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }


    @Override
    public List<NotificationResponse> searchNotifications(
            UUID userId,
            String query
    ) {

        if (query == null || query.isBlank()) {
            return getNotifications(userId);
        }

        return notificationRepository
                .searchByUserId(
                        userId,
                        query.trim()
                )
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }


    @Override
    public NotificationStatisticsResponse getStatistics(
            UUID userId
    ) {

        long total =
                notificationRepository.countByUserId(userId);

        long unread =
                notificationRepository.countByUserIdAndReadFalse(
                        userId
                );

        long read =
                notificationRepository.countByUserIdAndReadTrue(
                        userId
                );

        Instant now = Instant.now();

        Instant today =
                now.truncatedTo(
                        ChronoUnit.DAYS
                );

        Instant week =
                now.minus(
                        7,
                        ChronoUnit.DAYS
                );

        long todayCount =
                notificationRepository.countCreatedSince(
                        userId,
                        today
                );

        long weekCount =
                notificationRepository.countCreatedSince(
                        userId,
                        week
                );

        return NotificationStatisticsResponse.builder()
                .total(total)
                .unread(unread)
                .read(read)
                .today(todayCount)
                .thisWeek(weekCount)
                .build();
    }


    @Override
    @Transactional
    public NotificationResponse createNotification(
            CreateNotificationRequest request
    ) {

        Notification notification =
                Notification.builder()
                        .userId(request.getUserId())
                        .title(request.getTitle())
                        .message(request.getMessage())
                        .category(request.getCategory())
                        .type(request.getType())
                        .channel(request.getChannel())
                        .referenceId(request.getReferenceId())
                        .referenceType(request.getReferenceType())
                        .read(false)
                        .createdAt(Instant.now())
                        .build();

        Notification saved =
                notificationRepository.save(notification);
        deliveryCreationService
                .createDeliveries(notification);

        return notificationMapper.toResponse(saved);
    }
}
