package org.tradepulse.notification_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.tradepulse.notificationservice.dto.request.RegisterDeviceRequest;
import org.tradepulse.notificationservice.dto.response.NotificationDeviceResponse;
import org.tradepulse.notificationservice.service.NotificationDeviceService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notifications/devices")
@RequiredArgsConstructor
public class NotificationDeviceController {

    private final NotificationDeviceService deviceService;


    /*
     * ============================================================
     * Register device
     * ============================================================
     */

    @PostMapping
    public ResponseEntity<NotificationDeviceResponse>
    registerDevice(
            @RequestAttribute("userId") UUID userId,
            @Valid @RequestBody RegisterDeviceRequest request
    ) {

        return ResponseEntity.ok(
                deviceService.registerDevice(
                        userId,
                        request
                )
        );
    }


    /*
     * ============================================================
     * Unregister device
     * ============================================================
     */

    @DeleteMapping("/{deviceToken}")
    public ResponseEntity<Void> unregisterDevice(
            @RequestAttribute("userId") UUID userId,
            @PathVariable String deviceToken
    ) {

        deviceService.unregisterDevice(
                userId,
                deviceToken
        );

        return ResponseEntity.noContent().build();
    }


    /*
     * ============================================================
     * Optional internal/user endpoint
     * ============================================================
     */

    @GetMapping
    public ResponseEntity<List<NotificationDeviceResponse>>
    getDevices(
            @RequestAttribute("userId") UUID userId
    ) {

        return ResponseEntity.ok(
                deviceService.getUserDevices(userId)
        );
    }
}
