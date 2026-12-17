package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.tradepulse.notification_service.ToastNotificationService;

import java.util.UUID;

@RestController
@RequestMapping("/notifications/toasts")
@RequiredArgsConstructor
public class ToastNotificationController {

    private final ToastNotificationService toastService;


    @PostMapping("/{toastId}/acknowledge")
    public ResponseEntity<Void> acknowledgeToast(
            @RequestAttribute("userId") UUID userId,
            @PathVariable UUID toastId
    ) {

        toastService.acknowledgeToast(
                userId,
                toastId
        );

        return ResponseEntity.noContent().build();
    }
}
