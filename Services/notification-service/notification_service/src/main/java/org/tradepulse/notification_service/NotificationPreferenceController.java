package org.tradepulse.notification_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.tradepulse.notificationservice.dto.request.NotificationPreferencesRequest;
import org.tradepulse.notificationservice.dto.response.NotificationPreferencesResponse;
import org.tradepulse.notificationservice.service.NotificationPreferenceService;

import java.util.UUID;

@RestController
@RequestMapping("/notifications/preferences")
@RequiredArgsConstructor
public class NotificationPreferenceController {

    private final NotificationPreferenceService preferenceService;


    /*
     * ============================================================
     * Get preferences
     * ============================================================
     */

    @GetMapping
    public ResponseEntity<NotificationPreferencesResponse>
    getPreferences(
            @RequestAttribute("userId") UUID userId
    ) {

        return ResponseEntity.ok(
                preferenceService.getPreferences(userId)
        );
    }


    /*
     * ============================================================
     * Update preferences
     * ============================================================
     */

    @PutMapping
    public ResponseEntity<NotificationPreferencesResponse>
    updatePreferences(
            @RequestAttribute("userId") UUID userId,
            @Valid @RequestBody NotificationPreferencesRequest request
    ) {

        return ResponseEntity.ok(
                preferenceService.updatePreferences(
                        userId,
                        request
                )
        );
    }
}
