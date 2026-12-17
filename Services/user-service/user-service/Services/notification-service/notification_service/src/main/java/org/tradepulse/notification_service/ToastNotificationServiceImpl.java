package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.ToastNotificationNotFoundException;
import org.tradepulse.notification_service.ToastNotificationRepository;
import org.tradepulse.notification_service.ToastNotificationService;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ToastNotificationServiceImpl
        implements ToastNotificationService {

    private final ToastNotificationRepository repository;


    @Override
    @Transactional
    public void acknowledgeToast(
            UUID userId,
            UUID toastId
    ) {

        int updated =
                repository.acknowledge(
                        toastId,
                        userId,
                        Instant.now()
                );

        if (updated == 0) {
            throw new ToastNotificationNotFoundException(
                    toastId
            );
        }
    }
}
