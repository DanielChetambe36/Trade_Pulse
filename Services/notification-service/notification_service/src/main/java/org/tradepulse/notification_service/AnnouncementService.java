package org.tradepulse.notification_service;

import org.tradepulse.notification_service.AnnouncementResponse;

import java.util.List;

public interface AnnouncementService {

    List<AnnouncementResponse> getAnnouncements();
}
