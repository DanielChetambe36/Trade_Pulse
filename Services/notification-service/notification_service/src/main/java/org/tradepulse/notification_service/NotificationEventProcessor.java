package org.tradepulse.notification_service;

import org.tradepulse.notification_service.TradePulseEvent;

public interface NotificationEventProcessor {

    void process(
            TradePulseEvent event
    );
}
