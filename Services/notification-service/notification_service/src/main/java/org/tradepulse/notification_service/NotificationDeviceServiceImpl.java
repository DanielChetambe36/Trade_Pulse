package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.RegisterDeviceRequest;
import org.tradepulse.notification_service.NotificationDeviceResponse;
import org.tradepulse.notification_service.NotificationDevice;
import org.tradepulse.notification_service.NotificationMapper;
import org.tradepulse.notification_service.NotificationDeviceRepository;
import org.tradepulse.notification_service.NotificationDeviceService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationDeviceServiceImpl
        implements NotificationDeviceService {

    private final NotificationDeviceRepository repository;

    private final NotificationMapper mapper;


    @Override
    @Transactional
    public NotificationDeviceResponse registerDevice(
            UUID userId,
            RegisterDeviceRequest request
    ) {

        NotificationDevice device =
                repository.findByDeviceToken(
                                request.getDeviceToken()
                        )
                        .orElseGet(
                                () -> NotificationDevice.builder()
                                        .userId(userId)
                                        .deviceToken(
                                                request.getDeviceToken()
                                        )
                                        .active(true)
                                        .build()
                        );

        /*
         * If the same device token was previously registered
         * by another user, transfer ownership to the current
         * authenticated user.
         */
        device.setUserId(userId);
        device.setActive(true);

        NotificationDevice saved =
                repository.save(device);

        return mapper.toResponse(saved);
    }


    @Override
    @Transactional
    public void unregisterDevice(
            UUID userId,
            String deviceToken
    ) {

        repository.deactivateDevice(
                userId,
                deviceToken
        );
    }


    @Override
    @Transactional(readOnly = true)
    public List<NotificationDeviceResponse> getUserDevices(
            UUID userId
    ) {

        return repository
                .findByUserIdAndActiveTrue(userId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
