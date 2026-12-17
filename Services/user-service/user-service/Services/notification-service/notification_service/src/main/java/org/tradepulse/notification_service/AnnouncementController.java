package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.tradepulse.notification_service.AnnouncementResponse;
import org.tradepulse.notification_service.AnnouncementService;

import java.util.List;

@RestController
@RequestMapping("/notifications/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;


    @GetMapping
    public ResponseEntity<List<AnnouncementResponse>>
    getAnnouncements() {

        return ResponseEntity.ok(
                announcementService.getAnnouncements()
        );
    }
}
