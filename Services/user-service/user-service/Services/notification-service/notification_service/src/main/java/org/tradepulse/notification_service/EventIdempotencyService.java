package org.tradepulse.notification_service;

import org.tradepulse.notification_service.TradePulseEvent;

public interface EventIdempotencyService {

    boolean alreadyProcessed(
            TradePulseEvent event
    );

    void markProcessed(
            TradePulseEvent event
    );
}
