package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.AnnouncementResponse;
import org.tradepulse.notification_service.NotificationMapper;
import org.tradepulse.notification_service.AnnouncementRepository;
import org.tradepulse.notification_service.AnnouncementService;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AnnouncementServiceImpl
        implements AnnouncementService {

    private final AnnouncementRepository repository;

    private final NotificationMapper mapper;


    @Override
    public List<AnnouncementResponse> getAnnouncements() {

        return repository
                .findCurrentlyActive(Instant.now())
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
