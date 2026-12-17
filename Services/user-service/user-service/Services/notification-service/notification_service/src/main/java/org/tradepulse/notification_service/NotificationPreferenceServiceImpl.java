package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.NotificationPreferencesRequest;
import org.tradepulse.notification_service.NotificationPreferencesResponse;
import org.tradepulse.notification_service.NotificationPreference;
import org.tradepulse.notification_service.NotificationPreferenceNotFoundException;
import org.tradepulse.notification_service.NotificationMapper;
import org.tradepulse.notification_service.NotificationPreferenceRepository;
import org.tradepulse.notification_service.NotificationPreferenceService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationPreferenceServiceImpl
        implements NotificationPreferenceService {

    private final NotificationPreferenceRepository repository;

    private final NotificationMapper mapper;


    @Override
    @Transactional
    public NotificationPreferencesResponse getPreferences(
            UUID userId
    ) {

        NotificationPreference preference =
                repository.findByUserId(userId)
                        .orElseGet(
                                () -> createDefaultPreferences(userId)
                        );

        return mapper.toResponse(preference);
    }


    @Override
    @Transactional
    public NotificationPreferencesResponse updatePreferences(
            UUID userId,
            NotificationPreferencesRequest request
    ) {

        NotificationPreference preference =
                repository.findByUserId(userId)
                        .orElseGet(
                                () -> createDefaultPreferences(userId)
                        );

        preference.setOrderNotifications(
                request.getOrderNotifications()
        );

        preference.setPaymentNotifications(
                request.getPaymentNotifications()
        );

        preference.setDeliveryNotifications(
                request.getDeliveryNotifications()
        );

        preference.setInventoryNotifications(
                request.getInventoryNotifications()
        );

        preference.setPromotionNotifications(
                request.getPromotionNotifications()
        );

        preference.setBillingNotifications(
                request.getBillingNotifications()
        );

        preference.setAccountNotifications(
                request.getAccountNotifications()
        );

        preference.setSecurityNotifications(
                request.getSecurityNotifications()
        );

        preference.setPushEnabled(
                request.getPushEnabled()
        );

        preference.setEmailEnabled(
                request.getEmailEnabled()
        );

        preference.setSmsEnabled(
                request.getSmsEnabled()
        );

        preference.setInAppEnabled(
                request.getInAppEnabled()
        );

        return mapper.toResponse(
                repository.save(preference)
        );
    }


    @Override
    @Transactional
    public boolean isCategoryEnabled(
            UUID userId,
            String category
    ) {

        NotificationPreference preference =
                repository.findByUserId(userId)
                        .orElseGet(
                                () -> createDefaultPreferences(userId)
                        );

        return switch (
                category.toUpperCase()
                ) {

            case "ORDER" ->
                    preference.isOrderNotifications();

            case "PAYMENT" ->
                    preference.isPaymentNotifications();

            case "DELIVERY" ->
                    preference.isDeliveryNotifications();

            case "INVENTORY" ->
                    preference.isInventoryNotifications();

            case "PROMOTION" ->
                    preference.isPromotionNotifications();

            case "BILLING" ->
                    preference.isBillingNotifications();

            case "ACCOUNT" ->
                    preference.isAccountNotifications();

            case "SECURITY" ->
                    preference.isSecurityNotifications();

            case "SYSTEM" ->
                    true;

            default ->
                    true;
        };
    }


    private NotificationPreference createDefaultPreferences(
            UUID userId
    ) {

        NotificationPreference preference =
                NotificationPreference.builder()
                        .userId(userId)
                        .build();

        return repository.save(preference);
    }
}
