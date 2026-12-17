package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.notification.NotificationResponse;
import org.tradepulse.courier_service.entity.Notification;
import org.tradepulse.courier_service.exception.NotificationNotFoundException;
import org.tradepulse.courier_service.mapper.NotificationMapper;
import org.tradepulse.courier_service.repository.NotificationRepository;
import org.tradepulse.courier_service.service.NotificationService;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getNotifications(
            UUID courierId,
            Pageable pageable
    ) {

        return notificationRepository
                .findByCourierIdOrderByCreatedAtDesc(
                        courierId,
                        pageable
                )
                .map(notificationMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getUnreadNotifications(
            UUID courierId,
            Pageable pageable
    ) {

        return notificationRepository
                .findByCourierIdAndReadFalseOrderByCreatedAtDesc(
                        courierId,
                        pageable
                )
                .map(notificationMapper::toResponse);
    }

    @Override
    public NotificationResponse markAsRead(UUID notificationId) {

        Notification notification = findNotification(notificationId);

        notification.setRead(true);
        notification.setReadAt(LocalDateTime.now());

        notification = notificationRepository.save(notification);

        return notificationMapper.toResponse(notification);
    }

    @Override
    public void markAllAsRead(UUID courierId) {

        notificationRepository
                .findByCourierIdAndReadFalse(courierId)
                .forEach(notification -> {
                    notification.setRead(true);
                    notification.setReadAt(LocalDateTime.now());
                });
    }

    @Override
    public void deleteNotification(UUID notificationId) {

        Notification notification = findNotification(notificationId);

        notificationRepository.delete(notification);
    }

    private Notification findNotification(UUID id) {

        return notificationRepository.findById(id)
                .orElseThrow(() ->
                        new NotificationNotFoundException(
                                "Notification not found."
                        ));
    }

}
